# Autó márka szótár: (1 pont)
# - azonosító
# - megnevezés
#
CREATE TABLE IF NOT EXISTS auto_marka_szotar(
    azonosito  BIGINT AUTO_INCREMENT PRIMARY KEY ,
    megnevezes VARCHAR(255) NOT NULL  UNIQUE,
    engedelyezett_e BOOLEAN NOT NULL
)
