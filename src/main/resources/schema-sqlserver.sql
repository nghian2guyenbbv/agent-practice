-- SQL Server example script (column names match PhysicalNamingStrategyStandardImpl)

IF OBJECT_ID('dbo.orders', 'U') IS NULL
CREATE TABLE dbo.orders (
    id                BIGINT IDENTITY(1,1) PRIMARY KEY,
    orderId           NVARCHAR(255) NOT NULL,
    customerName      NVARCHAR(255) NULL,
    productName       NVARCHAR(255) NULL,
    status            NVARCHAR(255) NULL,
    currentLocation   NVARCHAR(255) NULL,
    expectedDelivery  DATE NULL,
    totalAmount       DECIMAL(38,2) NULL,
    paymentStatus     NVARCHAR(255) NULL,
    CONSTRAINT UQ_orders_orderId UNIQUE (orderId)
);

IF OBJECT_ID('dbo.refund_policy', 'U') IS NULL
CREATE TABLE dbo.refund_policy (
    id           BIGINT IDENTITY(1,1) PRIMARY KEY,
    orderStatus  NVARCHAR(255) NULL,
    eligible     BIT NOT NULL,
    message      NVARCHAR(255) NULL
);

IF OBJECT_ID('dbo.shipment_tracking', 'U') IS NULL
CREATE TABLE dbo.shipment_tracking (
    id                  BIGINT IDENTITY(1,1) PRIMARY KEY,
    order_id            NVARCHAR(255) NOT NULL,
    carrier             NVARCHAR(255) NULL,
    tracking_number     NVARCHAR(255) NULL,
    current_location    NVARCHAR(255) NULL,
    estimated_delivery  DATE NULL,
    shipment_status     NVARCHAR(255) NULL
);

-- Sample data
INSERT INTO dbo.orders (orderId, customerName, productName, status, currentLocation, expectedDelivery, totalAmount, paymentStatus) VALUES
('ORD-1001', N'Alice Nguyen', N'Wireless Headphones', 'SHIPPED',    N'Ho Chi Minh City Hub', '2026-12-05', 129.99, 'PAID'),
('ORD-1002', N'Bob Tran',     N'Mechanical Keyboard', 'PROCESSING', N'Warehouse A',          '2026-12-10',  89.50, 'PAID'),
('ORD-1003', N'Carol Le',     N'USB-C Hub',           'DELIVERED',  N'Customer Address',     '2026-11-25',  45.00, 'PAID'),
('ORD-1004', N'David Pham',   N'27" Monitor',         'CANCELLED',  NULL,                    NULL,         299.00, 'REFUNDED');

INSERT INTO dbo.refund_policy (orderStatus, eligible, message) VALUES
('PROCESSING', 1, N'Order has not shipped; full refund available.'),
('SHIPPED',    0, N'Order already shipped; refund after return is received.'),
('DELIVERED',  1, N'Refund available within 30 days of delivery.'),
('CANCELLED',  0, N'Order already cancelled and refunded.');

INSERT INTO dbo.shipment_tracking (order_id, carrier, tracking_number, current_location, estimated_delivery, shipment_status) VALUES
('ORD-1001', 'DHL',   'DHL123456789',  N'Ho Chi Minh City Hub', '2026-12-05', 'IN_TRANSIT'),
('ORD-1003', 'FedEx', 'FDX987654321',  N'Customer Address',     '2026-11-25', 'DELIVERED');
