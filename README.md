Para o controle de disciplinas, o sistema emprega um Conjunto (HashSet), garantindo que não haja disciplinas
duplicadas no catálogo acadêmico, aproveitando a característica única dos elementos nos Sets. Já o gerenciamento de matrículas
e notas é realizado através de um Mapa (HashMap), que associa o ID de cada estudante a uma lista de suas matrículas, criando 
uma estrutura de dados eficiente para consultas e cálculos de médias.

A arquitetura separada em classes especializadas - como GerenciadorAlunos, GerenciadorDisciplinas e GerenciadorNotas - mostra 
como cada tipo de coleção se adequa a diferentes necessidades: Lists para sequências ordenadas, Sets para grupos únicos e Maps 
para relações de chave-valor. O sistema oferece funcionalidades completas incluindo busca de alunos, cálculo de médias individuais
e por disciplina, ranking dos melhores estudantes, etc.

JOÃO PAULO MOURA SANTIAGO
