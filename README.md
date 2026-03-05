HTML Deepest Text Analyzer

Este projeto foi desenvolvido como parte de um desafio técnico com o objetivo de analisar um documento HTML a partir de uma URL e identificar qual texto está no nível mais profundo da estrutura hierárquica.
A solução foi implementada utilizando apenas bibliotecas nativas do Java, sem dependências externas, seguindo as restrições do desafio.

Descrição do Problema

Dada uma URL contendo um documento HTML, o programa deve:
Realizar a conexão com a URL
Ler o HTML linha por linha
Identificar textos presentes entre as tags
Determinar qual texto está no maior nível de profundidade
Detectar HTML malformado
Tratar erros de conexão

Estratégia e Arquitetura
Estrutura de Dados Utilizada

O HTML possui natureza hierárquica (tags aninhadas).
Para controlar os níveis de profundidade, foi utilizada uma Stack (Pilha).

A lógica funciona da seguinte forma:

Tag de abertura → push na pilha

Tag de fechamento → pop da pilha

Texto encontrado → comparar tamanho atual da pilha

A profundidade é determinada pelo tamanho atual da stack no momento em que o texto é encontrado.

 Fluxo do Algoritmo

Validar se a URL foi informada
Abrir conexão com a URL
Ler o HTML linha por linha

Para cada linha:
Se for tag de abertura → empilhar
Se for tag de fechamento → desempilhar
Se for texto → verificar profundidade
Validar se o HTML está bem formado
Imprimir o texto mais profundo encontrado

Tecnologias Utilizadas

Java 17+
java.net.URL
BufferedReader
InputStreamReader
Stack

Complexidade de Tempo: O(n)
O HTML é percorrido apenas uma vez.

Complexidade de Espaço: O(d)
Onde d representa a profundidade máxima de aninhamento.

👨‍💻 Autor

Guilherme Marçal
Estudante de Engenharia de Software
Foco em Backend Java
