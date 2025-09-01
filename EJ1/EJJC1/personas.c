#include <stdio.h>
#include <string.h>

#define MAX_PERSONAS 100
#define MAX_NOMBRE 50

// Definimos la estructura Persona
typedef struct {
    char nombre[MAX_NOMBRE];
    int edad;
} Persona;

int main() {
    Persona personas[MAX_PERSONAS];
    int contador = 0;
    int opcion;

    do {
        printf("\nMenu:\n");
        printf("1. Agregar persona\n");
        printf("2. Listar personas\n");
        printf("3. Salir\n");
        printf("Seleccione una opcion: ");
        scanf("%d", &opcion);
        getchar(); // Limpiar el buffer del teclado

        switch(opcion) {
            case 1:
                if (contador < MAX_PERSONAS) {
                    printf("Ingrese el nombre: ");
                    fgets(personas[contador].nombre, MAX_NOMBRE, stdin);
                    // Eliminar salto de linea de fgets
                    personas[contador].nombre[strcspn(personas[contador].nombre, "\n")] = '\0';

                    printf("Ingrese la edad: ");
                    scanf("%d", &personas[contador].edad);
                    getchar(); // limpiar buffer

                    contador++;
                    printf("Persona agregada correctamente.\n");
                } else {
                    printf("No se pueden agregar mas personas.\n");
                }
                break;

            case 2:
                if (contador == 0) {
                    printf("No hay personas registradas.\n");
                } else {
                    printf("\nLista de personas:\n");
                    for (int i = 0; i < contador; i++) {
                        printf("%d. %s - %d anios\n", i + 1, personas[i].nombre, personas[i].edad);
                    }
                }
                break;

            case 3:
                printf("Saliendo del programa.\n");
                break;

            default:
                printf("Opcion invalida. Intente de nuevo.\n");
        }

    } while (opcion != 3);

    return 0;
}
