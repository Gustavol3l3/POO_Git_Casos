# Guía de uso de Git

##  1 Creación del repositorio
El repositorio fue creado desde Eclipse:

File → Team → Share Project → Git

Esto generó la carpeta `.git` dentro del proyecto.

---

## 2️ Primer commit
Cada caso práctico desarrollado fue guardado en Git con un **commit independiente** y un mensaje descriptivo:

- **Caso 1:** Programa `UsuarioSimple` que utiliza la clase `Scanner` para leer datos desde teclado.  
- **Caso 2:** Clase `Estudiante` con atributos privados, constructor y métodos `get` y `set`.  
- **Caso 3:** Clase `CuentaBancaria` que permite depósitos, retiros y validaciones de saldo.

Los commits se realizaron desde la vista **Git Staging** en Eclipse, agregando los archivos al área de preparación (**Staged Changes**) para finalmente presionar **Commit**.

---

## 3️ Ramas
Se trabajó en la rama principal `master`.
Para crear nuevas ramas en Git se pueden usar los siguientes comandos:

git branch nombre_rama
git checkout nombre_rama


---

## 4️ Subida a GitHub
Para conectar con GitHub desde Eclipse:

Team → Remote → Push

Y se configura la URL del repositorio remoto.

---

## 5️ Comandos básicos
| Comando | Descripción |
|----------|-------------|
| `git status` | Ver cambios pendientes |
| `git add .` | Agregar archivos al área de preparación |
| `git commit -m "mensaje"` | Guardar cambios localmente |
| `git log` | Ver historial de commits |
| `git push` | Enviar cambios a GitHub |
| `git pull` | Descargar cambios del remoto |

---

## 6️ Conclusión
Con esta práctica se aprendió a:
- Crear repositorios locales con Eclipse  
- Realizar commits con mensajes claros  
- Organizar proyectos Java por casos  
- Documentar el proceso en un archivo Markdown

