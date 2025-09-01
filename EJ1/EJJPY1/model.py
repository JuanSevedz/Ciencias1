class Persona:
    def __init__(self, nombre="", edad=0, pais_origen="", telefono=""):
        self.nombre = nombre
        self.edad = edad
        self.pais_origen = pais_origen
        self.telefono = telefono

    def __str__(self):
        return f"Persona [nombre={self.nombre}, edad={self.edad}, paisOrigen={self.pais_origen}, telefono={self.telefono}]"


class Directorio:
    def __init__(self, tamanio=30):
        self.tamanio = tamanio
        self.lista_contactos = []
    
    def add_persona(self, persona):
        if len(self.lista_contactos) < self.tamanio:
            self.lista_contactos.append(persona)
            return True
        return False
    
    def ver_lista_contactos(self):
        if not self.lista_contactos:
            return "No hay contactos registrados."
        return "\n".join(str(p) for p in self.lista_contactos)
    
    def buscar_persona(self, nombre):
        for persona in self.lista_contactos:
            if persona.nombre.lower() == nombre.lower():
                return persona
        return None
    
    def eliminar_persona(self, nombre):
        for i, persona in enumerate(self.lista_contactos):
            if persona.nombre.lower() == nombre.lower():
                del self.lista_contactos[i]
                return True
        return False
