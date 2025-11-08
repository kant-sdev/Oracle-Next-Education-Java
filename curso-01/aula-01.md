# Primeiro Programa em Java — Resumo

```java
public class Main {
  public static void main(String[] args) {
    System.out.println("Hello World");
  }
}
```

## Estrutura Básica
- **public class Main** — Declara a classe principal (arquivo deve se chamar `Main.java`).
- **public static void main(String[] args)** — Ponto de entrada do programa.
  - `public`: acessível de qualquer lugar.
  - `static`: pertence à classe (não precisa instanciar).
  - `void`: não retorna valor.
  - `String[] args`: recebe argumentos do terminal.

## Exemplos de execução com `args`
```bash
java Main ola mundo
```
No código:
```java
System.out.println(args[0]); // "ola"
System.out.println(args[1]); // "mundo"
```

## Tipos de saída
### `System.out.print()`
Imprime sem quebra de linha.
```java
System.out.print("Olá ");
System.out.print("Mundo!");
```

### `System.out.println()`
Imprime com quebra de linha.
```java
System.out.println("Nome: " + nome);
```

### `System.out.printf()`
Permite formatação com placeholders:
```java
System.out.printf("Nome: %s | Idade: %d | Altura: %.2f%n", nome, idade, altura);
```

Placeholders comuns:
- `%s` — String
- `%d` — Inteiro
- `%f` — Float/Double
- `%.2f` — Float/Double com 2 casas decimais
- `%c` — Char
- `%b` — Boolean
- `%n` — Nova linha (recomendado vs `\n`)

## Dica
Use `println` para saídas simples e `printf` quando precisar de controle de formatação.

## Exemplo Prático

```java
public class Main {
  public static void main(String[] args) {
    String nome = "Icarus";
    int idade = 25;
    double nota = 9.75;

    System.out.println("Usando println:");
    System.out.println("Nome: " + nome + ", Idade: " + idade + ", Nota: " + nota);

    System.out.println("\nUsando printf:");
    System.out.printf("Nome: %s, Idade: %d, Nota: %.1f%n", nome, idade, nota);
  }
}
```