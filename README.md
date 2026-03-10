
# TP Spring IoC — Sélection dynamique des implémentations (POC)

## Objectif

Ce TP montre comment respecter le principe **OCP (Open/Closed Principle)** en Spring.  
La classe métier `MetierImpl` ne doit jamais être modifiée, tandis que l’implémentation
de `IDao` peut changer uniquement par **configuration**.

Le résultat dépend du DAO injecté :

| DAO | Valeur | Résultat calcul() |
|----|----|----|
| DaoImpl | 100.0 | 200.0 |
| DaoImpl2 | 150.0 | 300.0 |
| DaoFile | 180.0 | 360.0 |
| DaoApi | 220.0 | 440.0 |

---


# Mode 1 — Sélection par profils Spring

Le choix du DAO est fait en activant un **profil Spring** dans `Presentation2`.



Test 1 — Profil prod

<img width="511" height="247" alt="1" src="https://github.com/user-attachments/assets/2f6ca9c0-627d-48b8-9410-befc280d6274" />

Test 2 — Profil dev

<img width="442" height="193" alt="1 2" src="https://github.com/user-attachments/assets/65fa1f22-5e58-4d2a-acda-55454b4dc1a5" />

Test 3 — Profil file

<img width="433" height="185" alt="1 3" src="https://github.com/user-attachments/assets/0eebed9f-7f89-4b2f-a4bb-f6046138a788" />

Test 4 — Profil api

<img width="448" height="246" alt="1 4" src="https://github.com/user-attachments/assets/60f91315-41c6-4719-95d3-c6565b8978c4" />

# Mode 2 — Sélection par propriété externe

Le DAO est choisi via le fichier :

src/main/resources/app.properties

Exemple :

dao.target=daoApi

Test 1 — daoProd

dao.target=daoProd

<img width="460" height="231" alt="2 1" src="https://github.com/user-attachments/assets/1319d4f3-6b2d-4dfb-bfa2-cdc79e6e31fc" />


Test 2 — dao2

dao.target=dao2

<img width="440" height="225" alt="2 2" src="https://github.com/user-attachments/assets/0a4da6f4-6967-43f2-835d-5006d0f89ec3" />


Test 3 — daoFile

<img width="543" height="233" alt="2 3" src="https://github.com/user-attachments/assets/a874c6a9-34f7-4f3a-8ecf-c1d8081fa8bd" />

Test 4 — daoApi

dao.target=daoApi

<img width="456" height="245" alt="2 4" src="https://github.com/user-attachments/assets/d23a3e4e-7bfa-401f-bdf8-42f2239891b1" />

# Mode 3 — Sélection par alias Spring

La sélection est faite dans :

DaoAliasConfig.java


Exemple :

@Bean(name = "dao")
public IDao daoAlias(DaoApi target) {
return target;
}
Test 1 — Alias vers DaoImpl

<img width="477" height="220" alt="3 1" src="https://github.com/user-attachments/assets/3b555fd1-b8de-403e-b49f-1d1e1b31114c" />


Test 2 — Alias vers DaoImpl2

<img width="486" height="228" alt="3 2" src="https://github.com/user-attachments/assets/614135f0-d185-42b0-8d5f-2f6d04002422" />

Test 3 — Alias vers DaoFile

<img width="473" height="235" alt="3 3" src="https://github.com/user-attachments/assets/9c5e7f12-487a-444a-9fc6-1ed125e50bf9" />


Test 4 — Alias vers DaoApi

<img width="474" height="229" alt="3 4" src="https://github.com/user-attachments/assets/58df2064-b795-4694-b1bb-b2495a61046e" />
