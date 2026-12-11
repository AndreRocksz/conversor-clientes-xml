# Conversor de Clientes TXT para XML

Projeto desenvolvido durante o curso de Desenvolvimento Back-End Java da EBAC, no módulo de manipulação de arquivos.

## Sobre o projeto

O sistema realiza a leitura de um arquivo de texto contendo dados de clientes, interpreta seu conteúdo, transforma cada registro em um objeto Java e converte os objetos para o formato XML.

Além da exibição dos dados no console, o programa gera automaticamente um arquivo XML contendo os clientes importados.

## Objetivos

- Compreender a manipulação de arquivos em Java.
- Aplicar uma estrutura padronizada para armazenamento de dados.
- Realizar a leitura de arquivos linha a linha.
- Converter dados textuais em objetos Java.
- Representar objetos no formato XML.
- Compreender os conceitos de serialização, persistência e interoperabilidade.
- Aplicar boas práticas de organização e separação de responsabilidades.

## Funcionalidades

- Leitura de arquivos TXT utilizando BufferedReader.
- Separação dos atributos por ponto e vírgula.
- Conversão dos registros em objetos da classe Cliente.
- Armazenamento dos objetos em uma lista.
- Validação da estrutura dos registros.
- Tratamento de identificadores inválidos e campos vazios.
- Conversão manual de objetos para XML.
- Tratamento de caracteres especiais do XML.
- Exibição dos dados convertidos no console.
- Gravação do documento XML utilizando BufferedWriter.
- Tratamento de exceções de entrada e saída.

## Tecnologias e conceitos aplicados

- Java 25
- Programação Orientada a Objetos (POO)
- POJO (Plain Old Java Object)
- Encapsulamento
- Imutabilidade dos atributos
- Collections: List e ArrayList
- Manipulação de Strings e arrays
- BufferedReader e BufferedWriter
- API java.nio.file
- StringBuilder
- Text Blocks
- Try-with-resources
- Tratamento de exceções
- Serialização textual de objetos
- XML
- Separação de responsabilidades
- Git e GitHub

## Estrutura do projeto

- src/Main.java — coordenação da execução do sistema.
- src/Cliente.java — representação dos clientes e conversão dos atributos para XML.
- src/LeitorArquivo.java — leitura, interpretação e conversão dos registros em objetos.
- src/EscritorArquivo.java — geração e gravação do documento XML.
- dados/clientes.txt — arquivo de entrada criado manualmente.
- dados/clientes.xml — arquivo de saída gerado pelo programa.
- .gitignore — exclusão de arquivos locais e compilados.

## Formato dos dados de entrada

Cada linha do arquivo clientes.txt representa um cliente, seguindo a estrutura:

`id;nome;email`

Exemplo:

`1;André Rocha;andre@email.com`

## Formato dos dados de saída

O programa gera um documento XML contendo um elemento raiz chamado clientes, que reúne os registros individuais.

Cada cliente possui os elementos id, nome e email.

## Como executar

1. Clone o repositório.
2. Abra o projeto no IntelliJ IDEA ou em outra IDE compatível com Java.
3. Configure o JDK 25.
4. Certifique-se de que o arquivo dados/clientes.txt esteja presente.
5. Execute o método main da classe Main, utilizando a raiz do projeto como diretório de trabalho.
6. Observe os dados convertidos no console.
7. Acesse o arquivo dados/clientes.xml gerado pelo programa.

## Dependências

O projeto utiliza exclusivamente recursos da biblioteca padrão do Java, sem frameworks ou bibliotecas externas.

## Possíveis melhorias futuras

- Implementação da leitura e desserialização de arquivos XML.
- Cadastro e busca interativa de clientes.
- Validação de e-mails e identificadores duplicados.
- Exportação para JSON e CSV.
- Implementação de testes automatizados com JUnit.
- Utilização de APIs especializadas para processamento de XML.

## Autor

André Franco da Rocha

GitHub: https://github.com/AndreRocksz

Projeto desenvolvido para fins educacionais durante a formação em Desenvolvimento Back-End Java.