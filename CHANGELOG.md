# Notas de versão

- Layout 2027 (leiaute 021), conforme manual 3.2.5 e Nota Técnica 2026.001 v1.0. `COD_VER` passa a ser `021` quando `DT_INI` do Registro 0000 for a partir de 01/01/2027.
- Novo campo `IND_BENEFICIO` nos registros C197, C597, D197, D737 (campo 09), E111, E220 e 1921 (campo 05).
- Novo campo `COD_PROD` no registro C180 (campo 12).
- Os campos novos só são gerados para períodos a partir de 01/01/2027. Arquivos de períodos anteriores, inclusive retificações, continuam idênticos.
- As classes internas `GerarRegistro` desses 8 registros passam a receber `EfdIcms` no método `gerar(...)`. Quem usa a lib por `GerarEfdIcms` não precisa mudar nada.
