# EduConnect - Sistema de Gestão Educacional

Projeto acadêmico em Java, organizado em camadas e sem banco de dados (armazenamento temporário em listas).

## Requisitos
- JDK 17 ou superior
- Terminal ou IDE (IntelliJ IDEA, Eclipse ou VS Code com Extension Pack for Java)

## Compilar e executar
Na pasta `SGE_EduConnect`, execute:

```bash
javac -encoding UTF-8 -d out src/model/*.java src/repository/*.java src/service/*.java src/ui/*.java
java -cp out ui.Main
```

Os dados permanecem apenas enquanto o programa estiver em execução.

## Organização
- `model`: entidades, interface e abstração.
- `repository`: listas em memória.
- `service`: validações e regras de negócio.
- `ui`: menu e interação com o usuário.

## Observação de segurança
A autenticação está implementada no modelo para demonstrar interface e polimorfismo. Como o exercício usa armazenamento em memória, as senhas são mantidas em texto simples apenas para fins didáticos. Em produção, seria necessário armazenar hashes seguros, controlar permissões por perfil e persistir dados em banco.
