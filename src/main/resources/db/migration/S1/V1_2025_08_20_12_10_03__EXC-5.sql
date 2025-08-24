# Autó képek tábla: (1 pont)
# - azonosító
# - kedvenc_autó_azonositó
# - kep_tartalom

CREATE TABLE IF NOT EXISTS auto_kepek_tabla(
    azonosito  BIGINT AUTO_INCREMENT PRIMARY KEY ,
    kedvenc_auto_azonosito BIGINT NOT NULL ,
    kep_tartalom LONGBLOB NOT NULL ,

    CONSTRAINT fk_auto_kepek_tabla_kedvenc_auto_tabla
    FOREIGN KEY (kedvenc_auto_azonosito)
    REFERENCES kedvenc_autok_tabla (azonosito)
)