# Contribuer à CUTTINX

Merci de vouloir aider ! Toutes les contributions sont les bienvenues : code, traductions,
documentation, rapports de bug, idées d'effets ou de transitions.

## Par où commencer
- Regarde les tickets marqués **`good first issue`** : ce sont des tâches simples pour débuter.
- Pour une grosse modification, ouvre d'abord un ticket pour en discuter.
- La documentation, les rapports de bug et le passage des textes de l'interface dans `strings.xml`
  (pour permettre les traductions) sont d'excellents premiers pas.

## Compiler le projet
Voir [docs/BUILD.md](docs/BUILD.md). En résumé :
```bash
./gradlew :app:assembleDebug      # appli Android
./gradlew :desktop:run            # version PC
```

## Proposer une modification (Pull Request)
1. Fais un **fork** du dépôt, puis crée une branche : `git checkout -b ma-modif`.
2. Fais tes changements, avec des commits courts et clairs.
3. Vérifie que le projet compile et que les tests passent (voir [docs/TESTS.md](docs/TESTS.md)).
4. Ouvre une Pull Request en expliquant **ce que** tu changes et **pourquoi**.
   Si elle règle un ticket, écris `Closes #numéro`.

## Règles
- Pas de code, d'image, de son ou de police dont la licence n'autorise pas la redistribution.
  Ajoute toute nouvelle dépendance dans [docs/LICENSES.md](docs/LICENSES.md).
- Sois respectueux et bienveillant envers les autres contributeurs.

En contribuant, tu acceptes que ta contribution soit publiée sous la licence
[Apache 2.0](LICENSE) du projet.

---

*English: contributions are welcome! Look for `good first issue` tickets, fork the repo, open a
Pull Request explaining what and why. Contributions are licensed under Apache 2.0.*
