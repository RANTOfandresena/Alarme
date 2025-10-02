# Alarme - Application Android de Chronométrage

Une application Android moderne développée avec Jetpack Compose qui combine plusieurs outils de chronométrage en une seule interface élégante.

## 🚀 Fonctionnalités

### 🕐 Horloge
- Affichage de l'heure en temps réel
- Format 12h avec indicateur AM/PM
- Mise à jour automatique chaque seconde
- Interface moderne avec dégradé de couleurs

### ⏱️ Chronomètre
- Chronométrage précis avec affichage des millisecondes
- Contrôles de démarrage, pause et remise à zéro
- Interface intuitive pour un usage facile

### ⏰ Minuteur
- Configuration personnalisable des minutes et secondes
- Compte à rebours visuel
- Alerte sonore à la fin du décompte
- Possibilité de pause et reprise

### 🔔 Alarme
- Création et gestion de plusieurs alarmes
- Sélection de l'heure et des jours de la semaine
- Activation/désactivation individuelle des alarmes
- Notifications et vibrations

## 🛠️ Technologies Utilisées

- **Kotlin** - Langage de programmation principal
- **Jetpack Compose** - Framework UI moderne
- **Android Architecture Components** - MVVM pattern
- **Navigation Compose** - Navigation entre écrans
- **DataStore** - Stockage des préférences
- **Material Design 3** - Design system moderne

## 📱 Configuration Système

- **API Level minimum** : 21 (Android 5.0)
- **API Level cible** : 35 (Android 15)
- **Compile SDK** : 35
- **Java Version** : 11

## 🏗️ Architecture

L'application suit l'architecture MVVM (Model-View-ViewModel) avec :

```
app/src/main/java/mg/a/courdjetoack/
├── MainActivity.kt                 # Point d'entrée de l'application
├── MainViewModel.kt               # ViewModel principal
├── component/                     # Composants réutilisables
│   ├── HeaderComponet.kt
│   ├── NavigationBarComponent.kt
│   └── formulaire.kt
├── Screen/                        # Écrans de l'application
│   ├── activation/               # Écran d'activation
│   ├── alarm/                    # Gestion des alarmes
│   ├── chrono/                   # Chronomètre
│   ├── minuteur/                 # Minuteur
│   └── horlogeFrame.kt           # Affichage de l'horloge
├── service/                      # Services en arrière-plan
│   └── AlarmCheckService.kt
└── ui/theme/                     # Thème et couleurs
    ├── Color.kt
    ├── Theme.kt
    └── Type.kt
```

## 🎨 Interface Utilisateur

- **Design moderne** avec dégradé de couleurs (violet/bleu foncé)
- **Navigation par onglets** en bas de l'écran
- **Interface responsive** adaptée à différentes tailles d'écran
- **Thème sombre** par défaut pour un confort visuel

## 🔧 Installation et Compilation

1. **Cloner le projet**
   ```bash
   git clone https://github.com/RANTOfandresena/Alarme.git
   cd courdJetoack
   ```

2. **Ouvrir avec Android Studio**
   - Ouvrir Android Studio
   - Sélectionner "Open an existing project"
   - Naviguer vers le dossier du projet

3. **Synchroniser les dépendances**
   - Android Studio synchronisera automatiquement les dépendances Gradle
   - Ou utiliser : `./gradlew build`

4. **Compiler et installer**
   - Connecter un appareil Android ou démarrer un émulateur
   - Cliquer sur "Run" ou utiliser `./gradlew installDebug`

## 📋 Permissions

L'application requiert les permissions suivantes :
- `VIBRATE` - Pour les vibrations des alarmes

## 🚀 Utilisation

1. **Premier lancement** : L'application peut nécessiter une clé d'activation
2. **Navigation** : Utilisez les onglets en bas pour naviguer entre les fonctionnalités
3. **Horloge** : Affichage automatique de l'heure actuelle
4. **Chronomètre** : Touchez "Start" pour commencer, "Pause" pour suspendre
5. **Minuteur** : Configurez le temps souhaité et lancez le décompte
6. **Alarmes** : Créez et gérez vos alarmes personnalisées

## 🔮 Fonctionnalités Futures

- [ ] Thème clair/sombre
- [ ] Sauvegarde des alarmes
- [ ] Sons d'alarme personnalisés
- [ ] Widgets pour l'écran d'accueil
- [ ] Synchronisation avec le calendrier


## 👨‍💻 Développement

Développé avec ❤️ en utilisant les dernières technologies Android pour offrir une expérience utilisateur moderne et fluide.

---

*Version 1.0 - Développé avec Android Studio et Jetpack Compose*
