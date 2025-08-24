# Kedvenc autók tábla: (1 pont)
# - azonosító
# - autó_tipus_azonositó
# - felhasználó_azonositó
# - évjárat
# - szín
# - üzemanyag

CREATE TABLE IF NOT EXISTS kedvenc_autok_tabla(
    azonosito  BIGINT AUTO_INCREMENT PRIMARY KEY ,
    auto_tipus_azonosito BIGINT NOT NULL ,
    felhasznalo_azonosito BIGINT NOT NULL ,
    evjarat INTEGER NOT NULL ,
    szin VARCHAR(255) NOT NULL ,
    uzemanyag VARCHAR(255) NOT NULL ,

    CONSTRAINT fk_kedvenc_auto_tabla_auto_tipus_szotar
    FOREIGN KEY (auto_tipus_azonosito)
    REFERENCES auto_tipus_szotar(azonosito),

    CONSTRAINT fk_kedvenc_auto_tabla_felhasznalo_adtai
    FOREIGN KEY (felhasznalo_azonosito)
    REFERENCES felhasznalo_adatai (felhasznalo_id)

)