# Felhasználók adatai: (1 pont)
# - felhasználónév
# - jelszó
# - felhasználó típus (admin, user)
# - teljes név
# - aktív-e a felhasználói fiók
CREATE TABLE IF NOT EXISTS felhasznalo_adatai(
         felhasznalo_id BIGINT AUTO_INCREMENT PRIMARY KEY ,
         felhasznalo_nev VARCHAR(100) NOT NULL UNIQUE ,
         felhasznalo_tipusa VARCHAR(100) NOT NULL ,
         teljes_nev VARCHAR(100) NOT NULL ,
         jelszo VARCHAR(255) NOT NULL ,
         aktiv_e BOOLEAN NOT NULL,
         sikertelen_bejelentkezes INTEGER,
        torlesi_igeny BOOLEAN NOT NULL

)