/*
*
* Testes Baseados em Propriedades é um paradigma construído no princípio de criar propriedades que testarão o comportamento da unidade com uma especificada diversidade
* de dados com eficiência e flexiblidade para diversos casos.
* As vantagens dessa abordagem são: a variedade dos testes é ampla, cobrindo casos de borda e valores aleatórios, podendo ser personalizada para a regra do negócio, e também
* ajuda na diminuição de repetição (e verbosidade) do código ao gerar exemplos automaticamente, imparciais e não fixos.
* Exemplo: tendo definido limites e regras para os parâmetros em um método chamado calcularPeso(), posso criar uma propriedade para testar se a altura é inválida e joga exceção ao gerar valores fora do
* alcance aceitável e validar se a função de fato vai jogar uma exceção, como esperado.
*
*/