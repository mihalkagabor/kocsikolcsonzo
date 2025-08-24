# Autó típus szótár: (1 pont)
# -azonosító
# - autó_márka_azonosító
# - megnevezés
#
CREATE TABLE IF NOT EXISTS  auto_tipus_szotar(
         azonosito  BIGINT AUTO_INCREMENT PRIMARY KEY ,
         megnevezes VARCHAR(255) NOT NULL  UNIQUE,
        auto_marka_id BIGINT NOT NULL ,

    CONSTRAINT fk_auto_tipus_szotar_auto_marka_szotar
     FOREIGN KEY (auto_marka_id)
     REFERENCES auto_marka_szotar(azonosito)
)