CREATE TABLE refresh_tokens (
                                refresh_token_id SERIAL PRIMARY KEY,
                                token VARCHAR(255) NOT NULL UNIQUE,
                                expiry_date TIMESTAMP NOT NULL,
                                felhasznalo_id BIGINT NOT NULL,
                                CONSTRAINT fk_refresh_tokens_felhasznalo_adatai
                                    FOREIGN KEY (felhasznalo_id) REFERENCES felhasznalo_adatai(felhasznalo_id)
                                        ON DELETE CASCADE
);