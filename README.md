# TP2 - Sistema de Gestão de Aventureiros


## Como rodar o projeto

1. **Banco de Dados:** Ter o Docker instalado e rodar o container do PostgreSQL conforme as orientações do enunciado do TP2 (porta 5432).
2. **Schemas:** Garantir que o schema `audit` (legado) e o schema `aventura` (novo) existem no banco.
3. **Execução:** Rodar a aplicação via IntelliJ na classe DemoApplication ou usando o comando `mvn spring-boot:run`.

## Testes e Logs
Para validar as queries exigidas no PDF, existe uma classe de teste em:
`src/test/java/com/example/demo/ConsultasTest.java`

Ao rodar esse teste, o console do IntelliJ irá imprimir os SQLs formatados gerados pelo Hibernate para as consultas simples e as de agregação.
