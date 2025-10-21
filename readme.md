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