# Atividade 3 — O provador da Barbie

Projeto Maven com JUnit 5. Execute os testes na pasta do projeto com:

```bash
mvn test
```

## Três bugs identificados e corrigidos

1. **Percentual de desconto sem validação** — `precoComDesconto` aceitava percentuais negativos e maiores que 100. Agora lança `IllegalArgumentException` fora do intervalo permitido.
2. **Orçamento exato tratado como insuficiente** — `cabeNoOrcamento` usava `<`, embora a regra diga que o valor exato cabe. Agora usa `<=`.
3. **Limite de gala inclusivo** — `ehDeGala` usava `>= 200`, embora a regra diga “acima de R$ 200”. Agora usa `> 200`.

Os testes documentam o comportamento incorreto e o comportamento esperado nos cenários que revelam cada defeito. O desafio extra também verifica duas compras em sequência e que uma compra acima do saldo lança exceção sem alterar o orçamento.

## Verificação

Os testes foram executados primeiro contra o código original: 4 cenários falharam, revelando os três defeitos (os dois limites de desconto são casos distintos do mesmo bug). Depois das correções, `mvn test` executou 11 testes sem falhas.
# Provador
