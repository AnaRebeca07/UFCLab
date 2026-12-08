# UFCLab
O UFCLab é um programa cujo objetivo é o gerenciamento dos laboratórios e equipamentos utilizados em atividades acadêmicas da Universidade Federal do Ceará (UFC). O sistema é baseado em fazer reservas nos laboratórios e realizar empréstimos de equipamentos, com a distinção de discente e servidor.

# Ferramentas
O código do projeto foi escrito inteiramente em Java, com a aplicação dos conceitos de Programação Orientada a Objetos (POO):
- Modelagem por meio de classes e objetos, com atributos, métodos e a devida divisão de responsabilidades.
- Encapsulamento, herança, polimorfismo, sobrecarga de métodos e tratamento de exceções.
- Utilização de estruturas de dados como ArrayList e HashMap.
  
Além disso, optamos pela implementação de interface gráfica, fizemos persistência dos dados por meio de arquivos e criamos um diagrama de classes UML por meio do draw.io.   

# Funcionalidades
O sistema tem a capacidade de:
- Cadastrar laboratórios, centros e equipamentos, com as informações atreladas a eles.
- Cadastrar Solicitantes, com a extensão para Usuários e equipes de manutenção.
- Solicitar reserva do laboratório.
- Solicitar empréstimo do equipamento.
- Consultar o registro de reservas.
- Acompanhar os empréstimos realizados.
  
# Lógica de divisão de classes
A divisão de responsabilidade das classes segue da seguinte maneira:
## Centro
Classe que tem a função de dar a localização dos laboratórios e equipes de manutenção, podendo adicionar, remover e listar laboratórios que pertencem ao Centro específico.
## Laboratório
Classe que tem a função de dar a localização dos equipamentos, podendo adicionar, remover e listar equipamentos pertencentes ao laboratório. Além disso, a classe gerencia as reservas que foram feitas no laboratório, podendo adicionar e listar as reservas, tanto confirmadas quando concluídas.
## Equipamento
Classe que tem a função gerenciar os empréstimos do equipamento, podendo adicionar empréstimos e listá-los.
## Reserva
Classe que tem a função de guardar todas as reservas feitas de todos os laboratórios.
## Empréstimo
Classe que tem a função de guardar todas os empréstimos feitos de todos os equipamentos.
## Solicitante
Classe cuja função é guardar as informações de cada ingressante ao sistema, bem como as reservas e emprestimos.
## Usuário
Classe que herda de Solicitante, essa classe pode listar os empréstimos em atraso e em andamento.
## Manutenção
Classe que herda de Solicitante, essa classe tem a função de tornar os laboratórios e equipamentos indisponíveis, por meio de reservas e empréstimos da própria equipe. Por isso, essa equipe tem prioridade e pode marcar uma reserva no mesmo período que uma reserva de um usuário, possuindo prioridade.
## Discente
Classe que herda de Usuário, guarda as reservas e empréstimos de um discente.
## Servidor
Classe que herda de Usuário, guarda as reservas e empréstimos de um servidor da UFC.
## Consulta
Classe que tem a função de listar as informações relevantes do sistema, além de buscar Usuários, equipes de manutenção e checar a disponibilidade dos laboratórios e equipamentos.  
## Gerenciador
Classe que tem a função de realizar todas as ações principais do sistema: solicitar reserva e empréstimos, cancelar reservas e devolver equipamentos. Além disso, realiza o cadastro de novos objetos.

# Como utilizar o sistema
O sistema baseia-se em dois tipos de entradas:                                                                                      
1- Usuários:                                                                                                                        
1.1 - Cadastro ou login de Usuário.                                                                                                 
1.2 - Página do usuário, em que é possível acompanhar os empréstimos atuais, consultar o histórico de empréstimos e reservas anteriores. Caso o usuário seja discente, ele pode perder a autorização para solicitar empréstimos caso atrase na devolução do equipamento.                                                                                                                        
1.3 - Página para solicitar reservas e empréstimos.                                                                                 

2 - Administrador do sistema:                                                                                                       
2.1 - Cadastro de Centros, laboratórios, equipamento e equipes de manutenção.                                                       2.2 - Em cada página, é possível fazer listagem de informações importantes.                                                         
2.3 - A equipe de Manutenção pode fazer reservas e empréstimo, indicando que o laboratório e o equipamento respectivamente estão indisponíveis. 

