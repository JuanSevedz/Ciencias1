from model import Persona, Directorio
from view import VistaConsola

class Controller:
    def __init__(self):
        self.vista = VistaConsola()
        self.directorio = Directorio()

    def run(self):
        opcion = 0
        while opcion != 6:
            self.vista.mostrar_informacion("\n=== MENÚ PRINCIPAL ===\n"
                                           "1. Agregar persona\n"
                                           "2. Ver lista de contactos\n"
                                           "3. Buscar persona\n"
                                           "4. Eliminar persona\n"
                                           "5. Editar persona\n"
                                           "6. Salir\n")
            try:
                opcion = int(self.vista.leer_dato("Seleccione una opción: "))
            except ValueError:
                self.vista.mostrar_informacion("Opción inválida, ingrese un número.")
                continue

            if opcion == 1:
                self.agregar_persona()
            elif opcion == 2:
                self.vista.mostrar_informacion(self.directorio.ver_lista_contactos())
            elif opcion == 3:
                self.buscar_persona()
            elif opcion == 4:
                self.eliminar_persona()
            elif opcion == 5:
                self.editar_persona()
            elif opcion == 6:
                self.vista.mostrar_informacion("Saliendo del programa...")
            else:
                self.vista.mostrar_informacion("Opción no válida, intente de nuevo.")

    def agregar_persona(self):
        n = self.vista.leer_dato("Ingrese nombre de la persona: ")
        try:
            e = int(self.vista.leer_dato("Ingrese edad de la persona: "))
        except ValueError:
            self.vista.mostrar_informacion("Edad inválida, debe ser un número.")
            return
        po = self.vista.leer_dato("Ingrese país de origen de la persona: ")
        t = self.vista.leer_dato("Ingrese número telefónico de la persona: ")

        persona = Persona(n, e, po, t)
        if self.directorio.add_persona(persona):
            self.vista.mostrar_informacion("Persona agregada con éxito.")
        else:
            self.vista.mostrar_informacion("No se pudo agregar, directorio lleno.")

    def buscar_persona(self):
        nombre = self.vista.leer_dato("Ingrese el nombre a buscar: ")
        persona = self.directorio.buscar_persona(nombre)
        if persona:
            self.vista.mostrar_informacion(f"Encontrado: {persona}")
        else:
            self.vista.mostrar_informacion("No se encontró la persona.")

    def eliminar_persona(self):
        nombre = self.vista.leer_dato("Ingrese el nombre a eliminar: ")
        if self.directorio.eliminar_persona(nombre):
            self.vista.mostrar_informacion("Persona eliminada con éxito.")
        else:
            self.vista.mostrar_informacion("No se encontró la persona.")

    def editar_persona(self):
        nombre = self.vista.leer_dato("Ingrese el nombre de la persona a editar: ")
        persona = self.directorio.buscar_persona(nombre)
        if persona:
            self.vista.mostrar_informacion(f"Editando persona: {persona}")
            n = self.vista.leer_dato(f"Nuevo nombre (actual: {persona.nombre}): ")
            try:
                e = int(self.vista.leer_dato(f"Nueva edad (actual: {persona.edad}): "))
            except ValueError:
                self.vista.mostrar_informacion("Edad inválida, debe ser un número.")
                return
            po = self.vista.leer_dato(f"Nuevo país de origen (actual: {persona.pais_origen}): ")
            t = self.vista.leer_dato(f"Nuevo teléfono (actual: {persona.telefono}): ")

            persona.nombre = n
            persona.edad = e
            persona.pais_origen = po
            persona.telefono = t

            self.vista.mostrar_informacion("Persona editada con éxito.")
        else:
            self.vista.mostrar_informacion("No se encontró la persona.")
