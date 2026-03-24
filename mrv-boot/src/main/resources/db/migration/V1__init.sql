-- Nexa Carbon MRV Engine - Initial Schema
-- PostgreSQL 15 + TimescaleDB

-- Create extensions
CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

-- Assets table: Renewable and thermal energy generation plants
CREATE TABLE assets (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    asset_code VARCHAR(50) NOT NULL UNIQUE,
    name VARCHAR(255) NOT NULL,
    asset_type VARCHAR(50) NOT NULL,
    methodology VARCHAR(50) NOT NULL,
    location VARCHAR(255) NOT NULL,
    capacity_kwh DOUBLE PRECISION,
    status VARCHAR(50) NOT NULL DEFAULT 'ACTIVE',
    organization_id VARCHAR(255),
    created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_asset_code ON assets(asset_code);
CREATE INDEX idx_asset_type ON assets(asset_type);
CREATE INDEX idx_methodology ON assets(methodology);

-- IoT Data table: Sensor readings from plants (every 15 minutes)
CREATE TABLE iot_data (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    asset_id VARCHAR(255) NOT NULL,
    timestamp BIGINT NOT NULL,
    data_hash VARCHAR(64) NOT NULL,
    energy_produced DOUBLE PRECISION NOT NULL,
    temperature DOUBLE PRECISION,
    humidity DOUBLE PRECISION,
    irradiance DOUBLE PRECISION,
    wind_speed DOUBLE PRECISION,
    s3_location VARCHAR(255),
    status VARCHAR(50) DEFAULT 'VALID',
    validation_errors VARCHAR(500),
    ingestion_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_iot_asset_id ON iot_data(asset_id);
CREATE INDEX idx_iot_timestamp ON iot_data(timestamp);
CREATE INDEX idx_iot_asset_timestamp ON iot_data(asset_id, timestamp);
CREATE INDEX idx_iot_hash ON iot_data(data_hash);

-- MRV Reports table: Monitoring, Reporting & Verification reports
CREATE TABLE mrv_reports (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    report_code VARCHAR(50) NOT NULL UNIQUE,
    asset_id VARCHAR(255) NOT NULL,
    methodology VARCHAR(50) NOT NULL,
    period_start BIGINT NOT NULL,
    period_end BIGINT NOT NULL,
    total_emissions_avoided DOUBLE PRECISION NOT NULL,
    total_energy_produced DOUBLE PRECISION,
    report_hash VARCHAR(64) NOT NULL,
    status VARCHAR(50) NOT NULL DEFAULT 'DRAFT',
    generator_id VARCHAR(255),
    verifier_id VARCHAR(255),
    rejection_reason VARCHAR(500),
    blockchain_tx_hash VARCHAR(255),
    created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    submitted_at TIMESTAMP WITH TIME ZONE,
    verified_at TIMESTAMP WITH TIME ZONE,
    updated_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_report_code ON mrv_reports(report_code);
CREATE INDEX idx_report_asset_id ON mrv_reports(asset_id);
CREATE INDEX idx_report_status ON mrv_reports(status);
CREATE INDEX idx_report_period_start ON mrv_reports(period_start);
CREATE INDEX idx_report_submitted_at ON mrv_reports(submitted_at);

-- Carbon Credits table: Issued credits from verified reports
CREATE TABLE credits (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    credit_code VARCHAR(50) NOT NULL UNIQUE,
    asset_id VARCHAR(255) NOT NULL,
    report_id VARCHAR(255) NOT NULL,
    quantity BIGINT NOT NULL,
    state VARCHAR(50) NOT NULL DEFAULT 'EMITIDO',
    report_hash VARCHAR(64),
    buyer_id VARCHAR(255),
    blockchain_tx_hash VARCHAR(255),
    blockchain_address VARCHAR(255),
    issued_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    sold_at TIMESTAMP WITH TIME ZONE,
    updated_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_credit_code ON credits(credit_code);
CREATE INDEX idx_credit_asset_id ON credits(asset_id);
CREATE INDEX idx_credit_state ON credits(state);
CREATE INDEX idx_credit_issued_at ON credits(issued_at);

-- Domain Events table: Event sourcing audit log
CREATE TABLE domain_events (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    event_id UUID NOT NULL UNIQUE,
    event_type VARCHAR(100) NOT NULL,
    event_version INT NOT NULL DEFAULT 1,
    aggregate_id VARCHAR(255),
    aggregate_type VARCHAR(100),
    payload JSONB NOT NULL,
    occurred_at TIMESTAMP WITH TIME ZONE NOT NULL,
    recorded_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_domain_events_type ON domain_events(event_type);
CREATE INDEX idx_domain_events_aggregate ON domain_events(aggregate_id, aggregate_type);
CREATE INDEX idx_domain_events_occurred_at ON domain_events(occurred_at);

-- Audit table: Track all modifications for compliance
CREATE TABLE audit_log (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    entity_type VARCHAR(100) NOT NULL,
    entity_id VARCHAR(255) NOT NULL,
    action VARCHAR(50) NOT NULL,
    user_id VARCHAR(255),
    old_values JSONB,
    new_values JSONB,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_audit_entity ON audit_log(entity_type, entity_id);
CREATE INDEX idx_audit_created_at ON audit_log(created_at);

-- Sequences for code generation
CREATE SEQUENCE asset_sequence START 1000 INCREMENT 1;
CREATE SEQUENCE credit_sequence START 10000 INCREMENT 1;
CREATE SEQUENCE report_sequence START 5000 INCREMENT 1;

-- Trigger to update updated_at timestamp
CREATE OR REPLACE FUNCTION update_updated_at_column()
RETURNS TRIGGER AS $$
BEGIN
    NEW.updated_at = CURRENT_TIMESTAMP;
    RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER update_assets_updated_at BEFORE UPDATE ON assets
    FOR EACH ROW EXECUTE FUNCTION update_updated_at_column();

CREATE TRIGGER update_mrv_reports_updated_at BEFORE UPDATE ON mrv_reports
    FOR EACH ROW EXECUTE FUNCTION update_updated_at_column();

CREATE TRIGGER update_credits_updated_at BEFORE UPDATE ON credits
    FOR EACH ROW EXECUTE FUNCTION update_updated_at_column();

-- Grant permissions to application user
GRANT SELECT, INSERT, UPDATE, DELETE ON ALL TABLES IN SCHEMA public TO nexa_user;
GRANT USAGE, SELECT ON ALL SEQUENCES IN SCHEMA public TO nexa_user;
