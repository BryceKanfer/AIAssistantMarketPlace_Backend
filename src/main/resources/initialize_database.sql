-- 1. CART TABLE
CREATE TABLE cart (
    id BIGINT PRIMARY KEY GENERATED ALWAYS AS IDENTITY,
    item_amount INT NOT NULL,
    total NUMERIC(19,2) NOT NULL
);

-- 2. USER TABLE
CREATE TABLE "user" (
    id BIGINT PRIMARY KEY GENERATED ALWAYS AS IDENTITY,
    username VARCHAR(255) NOT NULL UNIQUE,
    first_name VARCHAR(255) NOT NULL,
    last_name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    date TIMESTAMP NOT NULL,
    billing_address VARCHAR(255) NOT NULL,
    profile_picture_url VARCHAR(255),
    status VARCHAR(50) NOT NULL,
    cart_id BIGINT,
    token VARCHAR(255),
    CONSTRAINT fk_user_cart FOREIGN KEY (cart_id) REFERENCES cart(id)
);

-- 3. AI_ASSISTANT TABLE
CREATE TABLE ai_assistant (
    id BIGINT PRIMARY KEY GENERATED ALWAYS AS IDENTITY,
    name VARCHAR(255) NOT NULL,
    file_name VARCHAR(255) NOT NULL UNIQUE,
    date TIMESTAMP NOT NULL,
    purchases INT NOT NULL,
    description TEXT NOT NULL,
    price NUMERIC(19,2) NOT NULL,
    seller_id BIGINT NOT NULL,
    average_rating DOUBLE PRECISION,
    status VARCHAR(50) NOT NULL,
    CONSTRAINT fk_ai_seller FOREIGN KEY (seller_id) REFERENCES "user"(id)
);

-- 4. RATING TABLE
CREATE TABLE rating (
    id BIGINT PRIMARY KEY GENERATED ALWAYS AS IDENTITY,
    user_id BIGINT NOT NULL,
    assistant_id BIGINT NOT NULL,
    date TIMESTAMP NOT NULL,
    description TEXT,
    stars DOUBLE PRECISION NOT NULL,
    status VARCHAR(50) NOT NULL,
    CONSTRAINT fk_rating_user FOREIGN KEY (user_id) REFERENCES "user"(id),
    CONSTRAINT fk_rating_assistant FOREIGN KEY (assistant_id) REFERENCES ai_assistant(id)
);

-- 5. REPORT TABLE
CREATE TABLE report (
    id BIGINT PRIMARY KEY GENERATED ALWAYS AS IDENTITY,
    user_id BIGINT NOT NULL,
    assistant_id BIGINT NOT NULL,
    date TIMESTAMP NOT NULL,
    description TEXT,
    report_type VARCHAR(50) NOT NULL,
    report_status VARCHAR(50) NOT NULL,
    CONSTRAINT fk_report_user FOREIGN KEY (user_id) REFERENCES "user"(id),
    CONSTRAINT fk_report_assistant FOREIGN KEY (assistant_id) REFERENCES ai_assistant(id)
);

-- 6. APP_TRANSACTION TABLE
CREATE TABLE app_transaction (
    id BIGINT PRIMARY KEY GENERATED ALWAYS AS IDENTITY,
    buyer_id BIGINT NOT NULL,
    seller_id BIGINT NOT NULL,
    assistant_id BIGINT NOT NULL,
    price NUMERIC(19,2) NOT NULL,
    date TIMESTAMP NOT NULL,
    payment_id VARCHAR(255) NOT NULL UNIQUE,
    payment_status VARCHAR(50) NOT NULL,
    payment_type VARCHAR(50) NOT NULL,
    CONSTRAINT fk_transaction_buyer FOREIGN KEY (buyer_id) REFERENCES "user"(id),
    CONSTRAINT fk_transaction_seller FOREIGN KEY (seller_id) REFERENCES "user"(id),
    CONSTRAINT fk_transaction_assistant FOREIGN KEY (assistant_id) REFERENCES ai_assistant(id)
);

-- 7. USER_ROLES TABLE
CREATE TABLE user_roles (
    user_id BIGINT NOT NULL,
    roles VARCHAR(50) NOT NULL,
    PRIMARY KEY (user_id, roles),
    CONSTRAINT fk_roles_user FOREIGN KEY (user_id) REFERENCES "user"(id)
);

-- 8. ASSISTANT_CATEGORIES TABLE
CREATE TABLE assistant_categories (
    assistant_id BIGINT NOT NULL,
    category VARCHAR(50) NOT NULL,
    PRIMARY KEY (assistant_id, category),
    CONSTRAINT fk_categories_assistant FOREIGN KEY (assistant_id) REFERENCES ai_assistant(id)
);

-- 9. USER_SUBSCRIPTIONS TABLE
CREATE TABLE user_subscriptions (
    user_id BIGINT NOT NULL,
    assistant_id BIGINT NOT NULL,
    PRIMARY KEY (user_id, assistant_id),
    CONSTRAINT fk_sub_user FOREIGN KEY (user_id) REFERENCES "user"(id),
    CONSTRAINT fk_sub_assistant FOREIGN KEY (assistant_id) REFERENCES ai_assistant(id)
);

-- 10. CART_ASSISTANTS TABLE
CREATE TABLE cart_assistants (
    cart_id BIGINT NOT NULL,
    assistant_id BIGINT NOT NULL,
    PRIMARY KEY (cart_id, assistant_id),
    CONSTRAINT fk_cart_assist_cart FOREIGN KEY (cart_id) REFERENCES cart(id),
    CONSTRAINT fk_cart_assist_assistant FOREIGN KEY (assistant_id) REFERENCES ai_assistant(id)
);