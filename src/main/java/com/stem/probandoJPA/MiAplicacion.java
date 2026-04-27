package com.stem.probandoJPA;

// Importamos las clases necesarias de Spring y Java
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import java.util.List;

// Esta anotación indica que esta clase es la aplicación principal de Spring Boot
@SpringBootApplication
public class MiAplicacion {

    // Método principal: arranca la aplicación Spring
    public static void main(String[] args) {
        SpringApplication.run(MiAplicacion.class, args);
    }

    // Este método se ejecuta automáticamente al iniciar la aplicación
    // CommandLineRunner es una interfaz que permite ejecutar código al inicio
    @Bean
    CommandLineRunner run(UsuarioRepository usuarioRepository) {
        return args -> {
            System.out.println("======= INICIANDO PRUEBAS CRUD =======");

            // 🔸 1. Crear usuarios
            // Creamos varios objetos Usuario con nombre y correo
            Usuario ana = new Usuario("Ana", "ana@email.com");
            Usuario pedro = new Usuario("Pedro", "pedro@email.com");
            Usuario laura = new Usuario("Laura", "laura@email.com");
            Usuario marco = new Usuario("Marco", "marco@email.com");
            Usuario sofia = new Usuario("Sofía", "sofia@email.com");

            // Guardamos cada usuario en la base de datos
            usuarioRepository.save(ana);
            usuarioRepository.save(pedro);
            usuarioRepository.save(laura);
            usuarioRepository.save(marco);
            usuarioRepository.save(sofia);
            System.out.println("✔ Usuarios creados");

            // 🔸 2. Leer todos los usuarios
            System.out.println("📄 Todos los usuarios:");
            // Obtenemos la lista completa de usuarios desde la base de datos
            List<Usuario> usuarios = usuarioRepository.findAll();
            // Recorremos e imprimimos cada usuario
            for (Usuario u : usuarios) {
                System.out.println(u);
            }

            // 🔸 3. Buscar un usuario por ID
            // Buscamos a Ana por su ID. Si no se encuentra, devuelve null
            Usuario encontrado = usuarioRepository.findById(ana.getId()).orElse(null);
            System.out.println("🔍 Usuario con ID " + ana.getId() + ": " + encontrado);

            // 🔸 4. Actualizar usuario
            // Si encontramos a Ana, cambiamos su nombre y lo guardamos de nuevo
            if (encontrado != null) {
                encontrado.setNombre("Ana Gómez");
                usuarioRepository.save(encontrado);
                System.out.println("✏ Usuario actualizado: " + encontrado);
            }

            // 🔸 5. Eliminar usuario
            // Eliminamos a Pedro usando su ID
            usuarioRepository.deleteById(pedro.getId());
            System.out.println("🗑 Usuario Pedro eliminado");

            // 🔸 6. Resultado final
            System.out.println("📦 Usuarios finales en la base de datos:");
            // Leemos e imprimimos los usuarios restantes
            List<Usuario> usuariosFinales = usuarioRepository.findAll();
            for (Usuario u : usuariosFinales) {
                System.out.println(u);
            }

            System.out.println("======= FIN DE LA DEMO CRUD =======");
        };
    }
}