<a id="readme-top"></a>
## About The Project: JavaSim

JavaSim is a zero-player simulation of a grid-based ecosystem featuring multiple interacting entities: Creatures, Predators, Hunters, and Food. Each entity follows its own behaviors and interactions within the simulated environment.

<b>Project Objective:</b> explore and apply core Java programming concepts by developing a multi-agent simulation with autonomous behaviors.

### Built With
[![Java](https://img.shields.io/badge/Java-%23ED8B00.svg?logo=openjdk&logoColor=white)](#)
[![Eclipse](https://img.shields.io/badge/Eclipse-FE7A16.svg?logo=Eclipse&logoColor=white)](#)

## Entity Behavior Demo

<img width="250" height="305" alt="CreatureBehavior" src="https://github.com/user-attachments/assets/c42b81f1-8eaa-473c-b944-3988a3bcf511" />

### Stage 1
🟦 Creature 🟩 Food 
- Food has a percentage chance to spawn at random locations on the grid.
- Creatures move toward the food to eat it.
- If creatures don't eat before their hunger counter reaches 0, they die and are removed from the grid.

--- 

<img width="250" height="305" alt="PredatorBehavior" src="https://github.com/user-attachments/assets/8b704388-be76-444c-8aaa-f795c40217af" />

### Stage 2
🟥 Predator 🟦 Creature
- Predators pursue the nearest creatures.
- If a predator enters a cell containing a creature, the creature is removed from the grid.
- Creatures can't defend, and predator's don't starve out.

---

<img width="250" height="305" alt="HunterBehavior" src="https://github.com/user-attachments/assets/a2f3d689-25d9-4679-81f2-d1222ecc743f" />

### Stage 3
🟪 Hunter 🟥 Predator 🟨 Attacking
- Hunters help protect creatures by going after predators.
- If a hunter's next move would take it into a predator occupied space, it attacks, dealing damage to the predator.
- If predator survives it retaliates and attacks the hunter.
- Predator may move away to pursue a creature, if the hunter also survives, it will continue to pursue.
- When a hunter or predator's health reaches 0, it is removed from the grid.

---

<img width="250" height="305" alt="CreatureReproduction" src="https://github.com/user-attachments/assets/1184cbd7-159c-4d0d-b85e-170688e27f5a" />

### Stage 4
🟦 Creature Reproduction
- Creatures continue to pursue food.
- If a creature ends up in an adjacent cell of another creature, they have a change to reproduce.
- Creatures will only reproduce after a cooldown period is met for both parents.
- On successful reproduction the offspring creature will appear in an empty adjacent cell of the parents.

---

## Getting Started

Follow the instructions below to set up and run JavaSim locally.

### Prerequisites

Before you can run this application locally, make sure you have the following tools and software installed:

- Java Development Kit (JDK)
- Eclipse IDE (or another Java IDE)
- Git (optional, for cloning the repository)

### Installation Instructions

1. Clone the repo
   ```
   > git clone https://github.com/mm-marcos/JavaSim.git
   ```
3. Open Eclipse IDE.
   ```
   > Select File → Import → Existing Projects into Workspace.
   > Select the cloned JavaSim project directory.
   > Click Finish to import the project.
   > For console view locate ModelDriver.java in the project.
   > For graphical UI locate SimulationApp.java in the project.
   ```
5. Run the application
   ```
   > Right-click the chosen file and select Run As → Java Application.
   ```

### Acknowledgments

AI tools were used as a supplementary learning and development resource throughout this project. All suggested code and explanations were reviewed, tested, and adapted as part of the development process.

<p align="right">[ <a href="#readme-top">Back to top</a> ]</p>






