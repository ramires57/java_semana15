const exercises = [
  { id: 1, title: "Contar del 1 al N", category: "Números", description: "Mostrar números desde 1 hasta N recursivamente.", input: "n", placeholder: "5", hint: "Ingresa un entero entre 1 y 1000.", code: "void contar(int n) {\n  if (n == 0) return;\n  contar(n - 1);\n  System.out.print(n + \" \");\n}" },
  { id: 2, title: "Contar de N a 1", category: "Números", description: "Mostrar números en orden descendente.", input: "n", placeholder: "5", hint: "Ingresa un entero entre 1 y 1000.", code: "void contar(int n) {\n  if (n == 0) return;\n  System.out.print(n + \" \");\n  contar(n - 1);\n}" },
  { id: 3, title: "Sumar números naturales", category: "Números", description: "Calcular la suma de 1 hasta N.", input: "n", placeholder: "10", hint: "Ingresa un entero entre 0 y 1000.", code: "long sumar(int n) {\n  if (n <= 1) return n;\n  return n + sumar(n - 1);\n}" },
  { id: 4, title: "Factorial", category: "Números", description: "Calcular el factorial de un número.", input: "n", placeholder: "5", hint: "Ingresa un entero entre 0 y 20.", code: "long factorial(int n) {\n  if (n <= 1) return 1;\n  return n * factorial(n - 1);\n}" },
  { id: 5, title: "Potencia", category: "Números", description: "Calcular una potencia sin usar Math.pow().", input: "n", placeholder: "2", second: "Exponente", secondPlaceholder: "3", hint: "La base puede ser negativa; el exponente debe ser de 0 a 1000.", code: "long potencia(int base, int exp) {\n  if (exp == 0) return 1;\n  return base * potencia(base, exp - 1);\n}" },
  { id: 6, title: "Fibonacci", category: "Números", description: "Obtener el término N de Fibonacci.", input: "n", placeholder: "10", hint: "Ingresa un entero entre 0 y 92.", code: "long fibonacci(int n, long[] memo) {\n  if (n <= 1) return n;\n  if (memo[n] != 0) return memo[n];\n  return memo[n] = fibonacci(n-1, memo)\n      + fibonacci(n-2, memo);\n}" },
  { id: 7, title: "Suma de dígitos", category: "Números", description: "Sumar los dígitos de un número entero positivo.", input: "n", placeholder: "1234", hint: "Ingresa un entero positivo.", code: "int sumarDigitos(int n) {\n  if (n < 10) return n;\n  return n % 10 + sumarDigitos(n / 10);\n}" },
  { id: 8, title: "Invertir número", category: "Números", description: "Invertir los dígitos de un número.", input: "n", placeholder: "12345", hint: "Ingresa un número entero.", code: "String invertir(String texto) {\n  if (texto.length() <= 1) return texto;\n  return invertir(texto.substring(1))\n      + texto.charAt(0);\n}" },
  { id: 9, title: "Contar dígitos", category: "Números", description: "Determinar cuántos dígitos contiene un número.", input: "n", placeholder: "2026", hint: "Ingresa un número entero.", code: "int contarDigitos(int n) {\n  if (n > -10 && n < 10) return 1;\n  return 1 + contarDigitos(n / 10);\n}" },
  { id: 10, title: "Máximo común divisor", category: "Números", description: "Calcular el MCD mediante el algoritmo de Euclides.", input: "n", placeholder: "48", second: "Segundo número", secondPlaceholder: "18", hint: "Ingresa dos enteros no negativos.", code: "long mcd(long a, long b) {\n  if (b == 0) return a;\n  return mcd(b, a % b);\n}" },
  { id: 11, title: "Invertir cadena", category: "Cadenas", description: "Mostrar una cadena de texto al revés.", input: "text", placeholder: "recursividad", hint: "Escribe el texto que deseas invertir.", code: "String invertir(String texto) {\n  if (texto.length() <= 1) return texto;\n  return invertir(texto.substring(1))\n      + texto.charAt(0);\n}" },
  { id: 12, title: "Palíndromo", category: "Cadenas", description: "Comprobar si una palabra se lee igual en ambos sentidos.", input: "text", placeholder: "reconocer", hint: "Se ignoran mayúsculas y espacios.", code: "boolean esPalindromo(String s, int i, int j) {\n  if (i >= j) return true;\n  return s.charAt(i) == s.charAt(j)\n      && esPalindromo(s, i + 1, j - 1);\n}" },
  { id: 13, title: "Buscar elemento", category: "Arreglos", description: "Buscar un elemento dentro de un arreglo.", input: "text", placeholder: "4, 8, 15, 16, 23, 42", second: "Valor a buscar", secondPlaceholder: "15", hint: "Ingresa enteros separados por comas. El resultado es el índice o -1.", code: "int buscar(int[] a, int valor, int i) {\n  if (i == a.length) return -1;\n  if (a[i] == valor) return i;\n  return buscar(a, valor, i + 1);\n}" },
  { id: 14, title: "Sumar arreglo", category: "Arreglos", description: "Calcular la suma de los elementos de un vector.", input: "text", placeholder: "3, 7, 2, 9", hint: "Ingresa una lista de enteros separados por comas.", code: "long sumar(int[] a, int i) {\n  if (i == a.length) return 0;\n  return a[i] + sumar(a, i + 1);\n}" },
  { id: 15, title: "Encontrar máximo", category: "Arreglos", description: "Obtener el valor máximo de un arreglo.", input: "text", placeholder: "3, 7, 2, 9", hint: "Ingresa una lista de enteros separados por comas.", code: "int maximo(int[] a, int i) {\n  if (i == a.length - 1) return a[i];\n  return Math.max(a[i], maximo(a, i + 1));\n}" },
  { id: 16, title: "Torres de Hanoi", category: "Clásicos", description: "Resolver el problema utilizando tres torres.", input: "n", placeholder: "3", hint: "Ingresa la cantidad de discos, entre 1 y 10.", code: "void hanoi(int n, char origen, char destino, char aux) {\n  if (n == 0) return;\n  hanoi(n-1, origen, aux, destino);\n  mover(n, origen, destino);\n  hanoi(n-1, aux, destino, origen);\n}" },
  { id: 17, title: "Búsqueda binaria", category: "Arreglos", description: "Buscar un elemento recursivamente en un arreglo ordenado.", input: "text", placeholder: "2, 5, 8, 12, 16, 23", second: "Valor a buscar", secondPlaceholder: "12", hint: "Arreglo ordenado ascendentemente; el resultado es el índice o -1.", code: "int buscar(int[] a, int valor, int izq, int der) {\n  if (izq > der) return -1;\n  int medio = (izq + der) / 2;\n  if (a[medio] == valor) return medio;\n  if (a[medio] > valor)\n    return buscar(a, valor, izq, medio - 1);\n  return buscar(a, valor, medio + 1, der);\n}" },
  { id: 18, title: "Permutaciones", category: "Cadenas", description: "Generar todas las combinaciones posibles de una palabra.", input: "text", placeholder: "sol", hint: "Escribe una palabra de máximo 8 caracteres.", code: "void permutar(String prefijo, String restante) {\n  if (restante.isEmpty()) {\n    System.out.println(prefijo);\n    return;\n  }\n  for (int i = 0; i < restante.length(); i++) {\n    permutar(prefijo + restante.charAt(i),\n        restante.substring(0, i)\n        + restante.substring(i + 1));\n  }\n}" },
  { id: 19, title: "Laberinto", category: "Clásicos", description: "Encontrar una ruta de salida mediante recursividad.", input: "text", placeholder: "S..#/.#.#/...E", hint: "Separa filas con /. Usa S (inicio), E (salida), # (pared) y . (camino).", code: "boolean resolver(char[][] m, int f, int c) {\n  if (fuera(m, f, c) || m[f][c] == '#') return false;\n  if (m[f][c] == 'E') return true;\n  m[f][c] = '#';\n  return resolver(m, f, c + 1) || resolver(m, f + 1, c)\n      || resolver(m, f, c - 1) || resolver(m, f - 1, c);\n}" },
  { id: 20, title: "Recorrido de árbol binario", category: "Árboles", description: "Implementar recorridos Preorden, Inorden y Postorden.", input: "text", placeholder: "1, 2, 3, 4, 5, #, 6", hint: "Ingresa valores en orden por niveles; # representa un nodo vacío.", code: "void inorden(Nodo nodo) {\n  if (nodo == null) return;\n  inorden(nodo.izquierdo);\n  System.out.print(nodo.valor + \" \");\n  inorden(nodo.derecho);\n}" }
];

const grid = document.querySelector("#exercise-grid");
const search = document.querySelector("#search");
const dialog = document.querySelector("#exercise-dialog");
const form = document.querySelector("#exercise-form");
let selectedExercise;

function renderExercises() {
  const query = search.value.trim().toLocaleLowerCase("es");
  const visible = exercises.filter((exercise) => {
    const matchesSearch = `${exercise.title} ${exercise.description} ${exercise.category}`.toLocaleLowerCase("es").includes(query);
    return matchesSearch;
  });
  grid.replaceChildren(...visible.map((exercise) => {
    const card = document.createElement("button");
    card.type = "button";
    card.className = "exercise-card";
    const top = document.createElement("div");
    top.className = "card-top";
    const number = document.createElement("span");
    number.className = "card-number";
    number.textContent = `EJ. ${String(exercise.id).padStart(2, "0")}`;
    const category = document.createElement("span");
    category.className = "card-category";
    category.textContent = exercise.category;
    top.append(number, category);
    const title = document.createElement("h3");
    title.className = "card-title";
    title.textContent = exercise.title;
    const description = document.createElement("p");
    description.className = "card-description";
    description.textContent = exercise.description;
    const bottom = document.createElement("div");
    bottom.className = "card-bottom";
    bottom.innerHTML = "<span>RECURSIÓN · JAVA</span><span class=\"card-arrow\" aria-hidden=\"true\">↗</span>";
    card.append(top, title, description, bottom);
    card.addEventListener("click", () => openExercise(exercise));
    return card;
  }));
  document.querySelector("#empty-state").hidden = visible.length > 0;
}

function openExercise(exercise) {
  selectedExercise = exercise;
  document.querySelector("#dialog-category").textContent = exercise.category;
  document.querySelector("#dialog-number").textContent = `EJERCICIO ${String(exercise.id).padStart(2, "0")}`;
  document.querySelector("#dialog-title").textContent = exercise.title;
  document.querySelector("#dialog-description").textContent = exercise.description;
  const input = document.querySelector("#exercise-input");
  const label = document.querySelector("#field-label");
  const secondInput = document.querySelector("#second-input");
  const secondLabel = document.querySelector("#second-label");
  label.textContent = exercise.input === "n" ? "Número" : "Datos";
  input.placeholder = exercise.placeholder;
  input.rows = exercise.input === "n" ? 1 : 3;
  input.value = "";
  input.inputMode = exercise.input === "n" ? "numeric" : "text";
  secondLabel.hidden = !exercise.second;
  secondInput.hidden = !exercise.second;
  secondInput.value = "";
  secondLabel.textContent = exercise.second || "";
  secondInput.placeholder = exercise.secondPlaceholder || "";
  secondInput.type = exercise.id === 5 || exercise.id === 10 ? "number" : "text";
  document.querySelector("#input-hint").textContent = exercise.hint;
  document.querySelector("#solution-code").textContent = exercise.code;
  document.querySelector("#result-output").textContent = "Ingresa los datos y ejecuta el ejercicio para ver el resultado.";
  document.querySelector("#result-state").textContent = "EN ESPERA";
  document.querySelector("#form-error").hidden = true;
  dialog.showModal();
  input.focus();
}

form.addEventListener("submit", async (event) => {
  event.preventDefault();
  const button = form.querySelector("button[type=submit]");
  const error = document.querySelector("#form-error");
  const output = document.querySelector("#result-output");
  const state = document.querySelector("#result-state");
  const payload = new URLSearchParams({ id: String(selectedExercise.id) });
  payload.set(selectedExercise.input === "n" ? "n" : "text", document.querySelector("#exercise-input").value);
  if (selectedExercise.second) payload.set("m", document.querySelector("#second-input").value);
  button.disabled = true;
  button.firstElementChild.textContent = "Calculando...";
  error.hidden = true;
  state.textContent = "EJECUTANDO";
  try {
    const response = await fetch("/api/solve", {
      method: "POST",
      headers: { "Content-Type": "application/x-www-form-urlencoded;charset=UTF-8" },
      body: payload
    });
    const result = await response.text();
    if (!response.ok) throw new Error(result);
    output.textContent = result;
    state.textContent = "COMPLETADO";
  } catch (requestError) {
    error.textContent = requestError.message || "No fue posible ejecutar el ejercicio.";
    error.hidden = false;
    state.textContent = "ERROR";
  } finally {
    button.disabled = false;
    button.firstElementChild.textContent = "Ejecutar ejercicio";
  }
});

document.querySelector("#close-dialog").addEventListener("click", () => dialog.close());
dialog.addEventListener("click", (event) => {
  if (event.target === dialog) dialog.close();
});
search.addEventListener("input", renderExercises);
document.addEventListener("keydown", (event) => {
  if (event.key === "/" && !["INPUT", "TEXTAREA"].includes(document.activeElement.tagName)) {
    event.preventDefault();
    search.focus();
  }
});

renderExercises();
