# EV Charging Network · Group 1

The static IA6 program creates and displays charging stations, their charging points and prepaid customer accounts. A station is one physical site. The full model also describes later work on prices, charging and account history.

## Run the project

1. Clone the [repository](https://github.com/wi25b151/EVchargingNetwork_1) or use **Code → Download ZIP** and extract it. Open the root `pom.xml` as a project in IntelliJ IDEA.
2. Select **Oracle OpenJDK 27.0.1.1** as the project SDK and Maven runner JDK. Load the Maven project and wait for dependencies. The tested Maven version is **3.9.16**. The compiler targets Java **17**.
3. Enable **Cucumber for Java** and **Gherkin** in Settings → Plugins. Run `RunCucumberTest` under `src/test/java/org/example` for the six scenarios. Feature files are in `src/test/resources/org/example`.
4. Run `ElectricChargingStationNetwork.main` under `src/main/java/org/example`. The console shows 10 stations, 33 points and 5 accounts. Each run generates new IDs.

With Maven and the JDK on your path, run these commands from the directory containing `pom.xml`.

```sh
mvn clean verify
java -cp target/classes org.example.ElectricChargingStationNetwork
```

## Assignments

| Task | Files |
| --- | --- |
| FA1 | [Glossary](docs/assignments/01_Define_the_Story/Glossary-Group1.pdf) |
| IA2 | [Owner and Customer story maps](docs/assignments/01_Define_the_Story/User-Story-Mapping-MVP_1.pdf) |
| FA3 | [Epics and user stories](docs/assignments/01_Define_the_Story/Epics-UserStories_1.pdf) |
| FA4 | [Issues](https://github.com/wi25b151/EVchargingNetwork_1/issues) · [Kanban](https://github.com/users/wi25b151/projects/7) |
| FA5 | [Domain model](docs/assignments/02_Develop_the_Requirements_Part1/Domain-Model_1.pdf) · [Editable Modelio project](docs/assignments/02_Develop_the_Requirements_Part1/Modelio-Project_1.zip) |
| IA6 | [Maven project with sources and tests](docs/assignments/02_Develop_the_Requirements_Part1/Project-MVP1_1.zip) |

The two maps contain 35 stories in 10 epics. O1 tasks were consolidated into O2 with matching suffixes. Issues 1–4 preserve the links to issues 5–8. The 19 MVP stories include six implemented IA6 stories. The other 13 and the 16 further ideas remain planned.

[Editable documents and maps](docs/assignments/01_Define_the_Story/sources/) · [Team presentation guide in German](docs/team/REQEP_Praesentationsleitfaden_Block2_FINAL.pdf) · [Guide source](docs/team/REQEP_Praesentationsleitfaden_Block2_FINAL.html)

Edit the HTML files in a text editor. To export, open one in Chrome with Lato available and print to PDF at 100% using the CSS page size, background graphics on and browser headers and footers off. The maps use A3 landscape. The other HTML documents use A4 portrait.

## Open the domain model

1. Install [Modelio 6.2](https://github.com/ModelioOpenSource/Modelio/releases) for your system. For Apple Silicon see the [community setup notes](https://github.com/ModelioOpenSource/Modelio/issues/147). Keep its runtime separate from the project JDK.
2. Download the Modelio ZIP using **Download raw file**. Extract it into an empty folder. This workspace must directly contain `EVChargingNetwork/project.conf` and `EVChargingNetwork/data/`.
3. Close any open project. Use **File → Switch workspace** and select the folder **containing** `EVChargingNetwork`. Double-click the project, expand `evchargingnetwork` and open the class diagram **EV Charging Network**. See the [Modelio workspace guide](https://github.com/ModelioOpenSource/Modelio/wiki/Modeler-_modeler_interface_workspace_view).
4. Work on a copy. Save with **File → Save**. Reopen the same workspace to continue.
