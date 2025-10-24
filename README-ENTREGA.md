## 🔄 EQUIVALÊNCIA TECNOLÓGICA:

Este projeto implementa os conceitos de **JAX-RS (JSR 311)** 
aprendidos em aula usando **Spring Boot**:

| Conceito JAX-RS | Implementação Spring Boot        | Equivalência |
|-----------------|----------------------------------|--------------|
| `@Path`         | `@RequestMapping`                | ✅   Igual   |
| `@GET`          | `@GetMapping`                    | ✅   Igual   |
| `@POST`         | `@PostMapping`                   | ✅   Igual   |
| `@PUT`          | `@PutMapping`                    | ✅ **Igual** |
| `@DELETE`       | `@DeleteMapping`                 | ✅ **Igual** |
| `@PathParam`    | `@PathVariable`                  | ✅ **Igual** |
| `@Produces`     | `produces = "application/json"`  | ✅ **Igual** |
| `@Consumes`     | `consumes = "application/json"`  | ✅ **Igual** |

Os conceitos REST são os mesmos, apenas a sintaxe é mais moderna e produtiva.

---

🎯 CONCEITOS JAX-RS APLICADOS:

- ✅ **Mapeamento de URLs** seguindo padrão REST
- ✅ **Verbos HTTP** corretos para cada operação
- ✅ **Parâmetros de caminho** para recursos específicos
- ✅ **Formato JSON** para entrada e saída de dados
- ✅ **Operações CRUD** completas seguindo padrão RESTful