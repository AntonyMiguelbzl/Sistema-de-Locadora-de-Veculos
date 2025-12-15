/*
a) Por que o atributo valorDiaria foi colocado na classe Veiculo e não repetido
nas classes Carro e Moto?

Porque tanto Carro quanto Moto possuem o conceito de valor da diária.
Colocar esse atributo na superclasse Veiculo evita duplicação de código,
promove reutilização e segue o princípio da Herança, onde características
comuns são centralizadas na classe mãe.

b) No método calcularAluguel, a assinatura é a mesma, mas o comportamento muda
entre Carro e Moto. Qual pilar da POO permite isso?

Esse comportamento é permitido pelo Polimorfismo.
Ele possibilita que objetos de classes diferentes sejam tratados de forma
uniforme através de uma referência comum (Veiculo), mas executem
implementações específicas conforme sua classe concreta.
*/
