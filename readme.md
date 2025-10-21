Lista de Tarefas Detalhada - App Monitor de Veículos

Esta lista pode ser usada em uma ferramenta de gerenciamento como Trello, Jira ou Asana.

Fase 1: Configuração do Projeto e Arquitetura Core

[ X ] T1.1: Criar novo projeto no Android Studio usando o template "Empty Activity" com Jetpack Compose.

[ X ] T1.2: Configurar o arquivo build.gradle.kts com todas as dependências necessárias:

ViewModel Compose

Navigation Compose

Room (Compiler, KTX)

Hilt (Android, Compiler)

Kotlin Coroutines

[ X ] T1.3: Criar a estrutura de pacotes (pastas) para a arquitetura MVVM: data, data.local (para Room), di (para Hilt), domain, ui, ui.screens, ui.theme.

[ X ] T1.4: Definir as entidades (Entities) do Room:

VehicleEntity (id, nome, marca, ano, hodometro)

PartEntity (id, vehicleId, nome, vidaUtilKm, vidaUtilMeses, dataInstalacao, kmInstalacao)

MaintenanceEntity (id, vehicleId, descricao, data, hodometro, custo)

FuelLogEntity (id, vehicleId, data, hodometro, litros, valor)

[ X ] T1.5: Criar os DAOs (Data Access Objects) para cada entidade com as funções básicas (insert, update, delete, get).

[ X ] T1.6: Criar a classe AppDatabase que herda de RoomDatabase.

[ X ] T1.7: Configurar o Hilt: criar a classe Application, o módulo de injeção para o banco de dados e o repositório.

[ X ] T1.8: Criar a classe MainRepository para abstrair o acesso aos DAOs.

Fase 2: Gerenciamento de Veículos

[ ] T2.1: Desenvolver a UI da tela "Adicionar/Editar Veículo" com Jetpack Compose (Campos de texto para nome, marca, etc.).

[ ] T2.2: Criar o AddVehicleViewModel para gerenciar a lógica da tela (salvar e validar dados).

[ ] T2.3: Desenvolver a UI da tela "Meus Veículos", que exibirá uma lista dos veículos cadastrados.

[ ] T2.4: Criar o VehicleListViewModel para buscar e expor a lista de veículos do banco de dados.

[ ] T2.5: Implementar a navegação entre a lista de veículos e a tela de adicionar/editar usando o Navigation Component.

Fase 3: Monitoramento de Peças e Manutenção

[ ] T3.1: Desenvolver a UI da tela de "Detalhes do Veículo", que mostrará informações gerais e uma lista de peças monitoradas.

[ ] T3.2: Criar a UI para "Adicionar Peça", permitindo que o usuário defina o nome da peça e seu intervalo de troca.

[ ] T3.3: Criar o VehicleDetailViewModel para gerenciar a lógica dessa tela e das peças.

[ ] T3.4: Desenvolver a UI para registrar uma "Nova Manutenção", com campos para descrição, data, hodômetro e custo.

[ ] T3.5: Implementar a lógica no ViewModel para salvar o registro de manutenção e atualizar o status da peça correspondente (resetar a contagem de km/tempo).

Fase 4: Controle de Combustível

[ ] T4.1: Desenvolver a UI da tela "Adicionar Abastecimento".

[ ] T4.2: Criar o AddFuelLogViewModel para salvar o novo registro de abastecimento.

[ ] T4.3: Implementar a lógica de cálculo da média de consumo.

Dica: Ao salvar um novo abastecimento, buscar o anterior para calcular a distância percorrida.

[ ] T4.4: Desenvolver a UI para exibir o "Histórico de Abastecimentos" do veículo.

Fase 5: Dashboard e Finalização

[ ] T5.1: Desenvolver a UI da tela principal (Dashboard).

[ ] T5.2: Criar o DashboardViewModel.

[ ] T5.3: Implementar a lógica no ViewModel para buscar e processar os dados a serem exibidos no Dashboard (consumo médio geral, peças próximas do vencimento).

[ ] T5.4: Adicionar ícone ao aplicativo.

[ ] T5.5: Realizar testes manuais completos em todas as funcionalidades.

[ ] T5.6: Revisar e refatorar o código, focando em legibilidade e performance.


🚗 Meu Carro - App Monitor de Veículos

Um aplicativo Android nativo para gerenciamento e monitoramento completo da saúde do seu veículo, construído com as tecnologias mais modernas do ecossistema Android.

📝 Sobre o Projeto

Meu Carro é um projeto desenvolvido para entusiastas e motoristas que desejam manter um controle detalhado sobre a saúde e o histórico de seus veículos. Com ele, é possível gerenciar múltiplos veículos, monitorar a vida útil de peças essenciais, registrar manutenções e controlar o consumo de combustível, tudo em um único lugar e com armazenamento de dados local no próprio dispositivo.

O principal objetivo é criar um aplicativo robusto, reativo e de fácil utilização, seguindo as melhores práticas de desenvolvimento Android.

✨ Funcionalidades Planejadas

🚘 Gerenciamento de Veículos: Adicione e edite as informações de todos os seus veículos (nome, marca, ano, hodômetro).

🔧 Monitoramento de Peças: Cadastre peças com vida útil em KM ou meses (ex: óleo, filtros, correias) e receba alertas quando a troca estiver próxima.

🛠️ Histórico de Manutenções: Mantenha um registro completo de todos os serviços realizados, incluindo descrição, data, hodômetro e custo.

⛽ Controle de Abastecimento: Registre cada abastecimento para acompanhar os gastos e calcular automaticamente a média de consumo (km/l).

📊 Dashboard Inteligente: Uma tela principal com um resumo da saúde do seu veículo, exibindo o consumo médio geral e as peças que precisam de atenção.

🛠️ Tecnologias e Arquitetura

Este projeto foi construído utilizando uma stack 100% moderna, focada em performance, escalabilidade e manutenibilidade.

Linguagem: Kotlin

Interface de Usuário (UI): Jetpack Compose (Abordagem declarativa e moderna)

Arquitetura: MVVM (Model-View-ViewModel)

Programação Assíncrona: Kotlin Coroutines & Flow para operações reativas e sem bloqueio da thread principal.

Banco de Dados: Room Persistence Library para armazenamento local robusto e seguro.

Injeção de Dependência: Hilt (Dagger) para gerenciar o ciclo de vida das dependências e facilitar os testes.

Navegação: Navigation Compose para gerenciar a navegação entre as telas de forma integrada.

Componentes de Ciclo de Vida: ViewModel Compose para manter o estado da UI de forma consciente do ciclo de vida.


Diagramas de Arquitetura - App Monitor de Veículos

Este documento contém os principais diagramas que representam a arquitetura e a estrutura de dados do aplicativo "Meu Carro".

1. Diagrama de Classes UML

Este diagrama ilustra as principais classes do projeto e como elas se relacionam dentro da arquitetura MVVM (Model-View-ViewModel). Ele mostra como a UI, os ViewModels, o Repositório e a camada de dados (Room) se comunicam.

Legenda:

+ representa um membro público (public)

- representa um membro privado (private)

<<...>> representa um estereótipo (ex: <<Interface>>, <<Entity>>)

A seta -----> indica uma dependência (uma classe usa a outra).

A seta com ponta vazia ───▷ indica herança ou implementação.

A linha com losango ───<> indica agregação/composição.

classDiagram
direction LR

    class VehicleListScreen {
        + VehicleListViewModel
        + onNavigateToAddVehicle()
    }

    class AddVehicleScreen {
        + AddVehicleViewModel
        + onSaveVehicle()
    }

    class VehicleListViewModel {
        - mainRepository: MainRepository
        + vehicles: StateFlow~List~VehicleEntity~~
        + getAllVehicles()
    }

    class AddVehicleViewModel {
        - mainRepository: MainRepository
        + saveVehicle(vehicle: VehicleEntity)
    }

    class MainRepository {
        - vehicleDao: VehicleDao
        - partDao: PartDao
        - maintenanceDao: MaintenanceDao
        - fuelLogDao: FuelLogDao
        + insertVehicle(vehicle)
        + getAllVehicles(): Flow~List~
    }

    class AppDatabase {
        <<RoomDatabase>>
        + vehicleDao(): VehicleDao
        + partDao(): PartDao
        + maintenanceDao(): MaintenanceDao
        + fuelLogDao(): FuelLogDao
    }

    class VehicleDao {
        <<Interface>>
        + insert(vehicle)
        + getAllVehicles()
    }

    class PartDao {
        <<Interface>>
    }
    class MaintenanceDao {
        <<Interface>>
    }
    class FuelLogDao {
        <<Interface>>
    }

    class VehicleEntity {
        <<Entity>>
        + id: Long
        + nome: String
        + marca: String
    }
    class PartEntity {
        <<Entity>>
        + id: Long
        + vehicleId: Long
        + nome: String
    }

    VehicleListScreen --> VehicleListViewModel
    AddVehicleScreen --> AddVehicleViewModel
    VehicleListViewModel --> MainRepository
    AddVehicleViewModel --> MainRepository
    MainRepository --> VehicleDao
    MainRepository --> PartDao
    MainRepository --> MaintenanceDao
    MainRepository --> FuelLogDao

    AppDatabase o-- VehicleDao
    AppDatabase o-- PartDao
    AppDatabase o-- MaintenanceDao
    AppDatabase o-- FuelLogDao

    VehicleDao ..> VehicleEntity
    PartDao ..> PartEntity


Fluxo de Dados: A Screen (UI) observa os dados do ViewModel. O ViewModel solicita os dados ao Repository. O Repository usa os DAOs para acessar o banco. O AppDatabase provê as instâncias dos DAOs.

2. Diagrama de Entidade-Relacionamento (ER)

Este diagrama foca exclusivamente na estrutura do banco de dados. Ele mostra as tabelas (nossas Entidades), suas colunas e como elas se relacionam através de chaves primárias (PK) e estrangeiras (FK). A notação "pé de galinha" (-||--|{) representa a relação "um para muitos".

erDiagram
vehicles {
Long id PK "Chave Primária"
String nome
String marca
Int ano
Int hodometro
}

    parts {
        Long id PK "Chave Primária"
        Long vehicleId FK "Chave Estrangeira"
        String nome
        Int vidaUtilKm
        Int vidaUtilMeses
        Long dataInstalacao
        Int kmInstalacao
    }

    maintenance_log {
        Long id PK "Chave Primária"
        Long vehicleId FK "Chave Estrangeira"
        String descricao
        Long data
        Int hodometro
        Double custo
    }

    fuel_log {
        Long id PK "Chave Primária"
        Long vehicleId FK "Chave Estrangeira"
        Long data
        Int hodometro
        Double litros
        Double valor
    }

    vehicles ||--|{ parts : "possui"
    vehicles ||--|{ maintenance_log : "possui"
    vehicles ||--|{ fuel_log : "possui"


Interpretação:

Um vehicle pode ter muitos registros de parts.

Um vehicle pode ter muitos registros em maintenance_log.

Um vehicle pode ter muitos registros em fuel_log.

O campo vehicleId em cada uma das outras tabelas é a chave estrangeira que cria o vínculo com o id da tabela vehicles.

3. Diagrama de Componentes UML

Este diagrama oferece uma visão de alto nível da arquitetura em camadas do aplicativo. Ele mostra os principais componentes lógicos e suas dependências, destacando a separação de responsabilidades.

graph TD
subgraph UI Layer [Camada de UI]
direction LR
A[Screens (Composables)]
B[ViewModels]
end

    subgraph Data Layer [Camada de Dados]
        C[MainRepository]
    end

    subgraph Persistence Layer [Camada de Persistência]
        direction LR
        D[AppDatabase (Room)]
        E[DAOs]
        F[Entities]
    end

    A -- "Observa e interage com" --> B
    B -- "Solicita/envia dados para" --> C
    C -- "Acessa dados via" --> E
    D -- "Fornece" --> E
    E -- "Manipula" --> F

    style Persistence Layer fill:#f9f,stroke:#333,stroke-width:2px
    style Data Layer fill:#ccf,stroke:#333,stroke-width:2px
    style UI Layer fill:#cfc,stroke:#333,stroke-width:2px


Explicação das Camadas:

Camada de UI: Responsável por exibir os dados na tela e capturar as interações do usuário. É composta pelas telas (Composables) e pelos ViewModels que gerenciam o estado da UI.

Camada de Dados: Atua como um intermediário. O Repository abstrai a origem dos dados, fornecendo uma API limpa para a camada de UI.

Camada de Persistência: Responsável por gerenciar o armazenamento local dos dados. O Room (Database, DAOs, Entities) cuida de toda a complexidade do banco de dados SQLite.