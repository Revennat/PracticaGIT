String nombre;
String a_paterno;
String a_materno;
Integer edad;
String sexo;
String correo;
String telefono;
String especialidad;
String matricula;

void main() {
    Scanner lr = new Scanner(System.in);
    Integer menuopc = 0;
    Universidad uni = new Universidad("UNIVERSIDAD TECNOLOGICA DE TORREON","ACA EN EL EJIDO EL AGUILA");
    List<Profesor> catalogoProfes = new ArrayList<>();
    List<Materia> catalogoMaterias = new ArrayList<>();
    List<Alumno> catalogoAlumni = new ArrayList<>();
    List<Grupo> catalogoGrupo = new ArrayList<>();

    Grupo gr1 = new Grupo("2","a","Nocturno");
    Alumno al1 = new Alumno("Carlos Emmanuel", "Renteria", "Najera", 20, "M", "aa@bb", "871****", "25420033");
    Profesor pr1 = new Profesor("Jorge Emilio", "Sanchez", "Sifuentes", 49, "M", "bb@aa.com" , "871****", "Contaduria");
    Materia mt1 = new Materia( 0 ,"Impuestos", pr1);

    catalogoGrupo.add(gr1);
    catalogoAlumni.add(al1);
    catalogoProfes.add(pr1);
    catalogoMaterias.add(mt1);

    uni.addGrupo(gr1);
    uni.getListaG().get(0).addAlumno(al1);
    uni.getListaG().get(0).getListaA().get(0).addMaterias(mt1);


    do {
        System.out.printf("----Selecciona una opcion----%n1) Universidad%n2) Grupo%n3) Alumno%n4) Materia%n5) Profesor%n6) Salir%n");
        menuopc = lr.nextInt();

        switch (menuopc){
            case 1:
                System.out.printf("----SELECCIONA UNA OPCION----%n1) Ver grupos de la universidad%n2) Agregar grupo a universidad%n");
                Integer uniopc = lr.nextInt();
                lr.nextLine();
                switch (uniopc){
                    case 1:
                        if(!uni.getListaG().isEmpty()) {
                            System.out.println("----Lista Grupos----");
                            for (Grupo gr : uni.getListaG()) {
                                int indice = uni.getListaG().indexOf(gr);

                                System.out.println((indice + 1) + " -- " + gr.toString());
                            }
                        }else{
                            System.out.println("no hay grupos en la universidad");
                        }
                        break;
                    case 2:
                        System.out.println("++++AGREGAR GRUPOS++++");
                        System.out.println("----Lista Grupos----");
                        for (Grupo gr : catalogoGrupo){
                            int indice = catalogoGrupo.indexOf(gr);
                            System.out.println((indice+1) + " -- " + gr.toString());
                        }
                        System.out.print("seleccione el grupo que quiere agregar: ");
                        int igroup = lr.nextInt();
                        uni.addGrupo(catalogoGrupo.get(igroup-1));
                        break;
                    default:
                        System.out.println("esa opcion no existe");
                        break;

                }

                break;
            case 2:
                System.out.printf("----SELECCIONA UNA OPCION----%n1) Crear Grupos%n2) Asignar alumno a un grupo%n");
                Integer opcgrup = lr.nextInt();
                lr.nextLine();

                switch (opcgrup){
                    case 1:
                        System.out.println("++++DATOS DEL GRUPO++++");
                        System.out.print("Grado del grupo: ");
                        String grupograd = lr.nextLine();

                        System.out.print("Seccion del grupo: ");
                        String gruposecc = lr.nextLine();

                        System.out.print("Turno del grupo: ");
                        String grupoturn = lr.nextLine();

                        catalogoGrupo.add(new Grupo(grupograd, gruposecc,grupoturn));
                        System.out.println("grupo agregado!");
                        break;
                    case 2:
                        if(!uni.getListaG().isEmpty()) {

                            System.out.println("en que grupo quieres agregar al alumno");
                            System.out.println("----Lista Grupos----");

                            for (Grupo gr : uni.getListaG()) {
                                int indice = uni.getListaG().indexOf(gr);

                                System.out.println((indice + 1) + " -- " + gr.toString());
                            }
                            int ingrpa = lr.nextInt();

                            for (Alumno a : catalogoAlumni){
                                int indice = catalogoAlumni.indexOf(a);
                                System.out.println((indice + 1) + " -- " + a.toString());
                            }
                            int incalm = lr.nextInt();

                            uni.getListaG().get(ingrpa-1).addAlumno(catalogoAlumni.get(incalm-1));
                            System.out.println("el alumno " + catalogoAlumni.get(incalm-1).nombre + "en el grupo: " + uni.getListaG().get(ingrpa-1).toString());
                        }else{
                            System.out.println("no hay grupos en la universidad");
                        }

                        break;
                }
                break;
            case 3:
                System.out.printf("----SELECCIONA UNA OPCION----%n1) Crear Alumno%n2) Asignar materia a un alumno%n3) Asignar calififacion a un alumno en cierta materia");
                Integer aluopc = lr.nextInt();
                lr.nextLine();

                switch (aluopc){
                    case 1:
                        catalogoAlumni.add(alumnoDatos(lr));
                        break;
                    case 2:
                        if(!uni.getListaG().isEmpty()) {
                            System.out.println("----Lista Grupos----");

                            for (Grupo gr : uni.getListaG()) {
                                int indice = uni.getListaG().indexOf(gr);
                                System.out.println((indice + 1) + " -- " + gr.toString());
                            }
                            System.out.println("en que grupo quieres agregar al alumno");
                            int ingrpa = lr.nextInt();
                            if (!uni.getListaG().get(ingrpa - 1).getListaA().isEmpty()) {
                                for (Alumno a : uni.getListaG().get(ingrpa - 1).getListaA()) {
                                    int indice = uni.getListaG().get(ingrpa - 1).getListaA().indexOf(a);
                                    System.out.println((indice + 1) + " -- " + a.toString());
                                }
                                System.out.println("a que alumno quieres agregar una materia");
                                int incalm = lr.nextInt();

                                for (Materia ma : catalogoMaterias) {
                                    int indice = catalogoMaterias.indexOf(ma);
                                    System.out.println((indice + 1) + " -- " + ma.toString());
                                }
                                System.out.println("elige la materia");
                                int inmaal = lr.nextInt();
                                uni.getListaG().get(ingrpa - 1).getListaA().get(incalm - 1).getListaM().add(catalogoMaterias.get(inmaal - 1));
                            }
                            else {
                                System.out.println("no hay alumnos en el grupo");
                            }
                        }else{
                            System.out.println("no hay grupos en la universidad");
                        }
                        break;
                    case 4:
                        if(!uni.getListaG().isEmpty()) {
                            for (Grupo gr : uni.getListaG()) {
                                int indice = uni.getListaG().indexOf(gr);
                                System.out.println((indice + 1) + " -- " + gr.toString());
                            }
                            System.out.println("en que grupo esta el alumno");
                            int ingrpa = lr.nextInt();

                            if (!uni.getListaG().get(ingrpa - 1).getListaA().isEmpty()) {
                                for (Alumno a : uni.getListaG().get(ingrpa - 1).getListaA()) {
                                    int indice = uni.getListaG().get(ingrpa - 1).getListaA().indexOf(a);
                                    System.out.println((indice + 1) + " -- " + a.toString());
                                }
                                System.out.println("cual es el alumno que quieres asinarle calififacion");
                                int incalm = lr.nextInt();

                                for (Materia ma : uni.getListaG().get(ingrpa - 1).getListaA().get(incalm-1).getListaM()) {
                                    int indice = catalogoMaterias.indexOf(ma);
                                    System.out.println((indice + 1) + " -- " + ma.toString());
                                }
                                System.out.println("elige la materia a cual quieres asingarle la caliifiacion");
                                int inmaal = lr.nextInt();

                                System.out.println("Que califiacion quieres darle?");
                                Integer calfmtal = lr.nextInt();

                                uni.getListaG().get(ingrpa - 1).getListaA().get(incalm - 1).getListaM().get(inmaal).setCalif(calfmtal);

                                System.out.println("calificacion asignada!");
                            }
                            else {
                                System.out.println("no hay alumnos en el grupo");
                            }
                        }else{
                            System.out.println("no hay grupos en la universidad");
                        }
                        break;
                    default:
                        System.out.println("opcion incorrecta eliga otra opcion");
                        break;
                }
                break;
            case 4:
                System.out.printf("----Selecciona una opcion----%n1) Crear materia%n2) Ver materias%n");
                Integer matopc = lr.nextInt();
                lr.nextLine();
                switch (matopc){
                    case 1:
                        System.out.println("++++DATOS DE LA MATERIA++++");
                        System.out.print("Valor de la materia: ");
                        Integer valmateria = lr.nextInt();
                        lr.nextLine();

                        System.out.print("Nombre de la materia: ");
                        String nommateria = lr.nextLine();

                        System.out.println("----LISTA DE PROFESORES----");
                        for (Profesor pr : catalogoProfes){
                            int indice = catalogoProfes.indexOf(pr);
                            System.out.println( (indice + 1) + " -- " + pr.toString());
                        }
                        System.out.print("Elige al profesor de la lista: ");
                        int profesor = lr.nextInt();
                        catalogoMaterias.add(new Materia(valmateria, nommateria, catalogoProfes.get(profesor-1)));
                        System.out.println("Materia creado!");
                        break;
                    case 2:
                        System.out.println("----LISTA DE MATERIAS----");
                        for (Materia mt : catalogoMaterias){
                            int indice = catalogoMaterias.indexOf(mt);
                            System.out.println((indice + 1)+ " -- " +mt.toString());
                        }
                        break;
                    default:
                        System.out.println("esa opcion no existe");
                        break;
                }
                break;
            case 5:
                System.out.printf("----Selecciona una opcion----%n1) Crear profesor%n2) Ver profesores%n");
                Integer profopc = lr.nextInt();
                lr.nextLine();
                switch (profopc){
                    case 1:
                        catalogoProfes.add(profesorDatos(lr));
                        break;
                    case 2:
                        System.out.println("----LISTA DE PROFESORES----");
                        for (Profesor pr : catalogoProfes){
                            int indice = catalogoProfes.indexOf(pr);
                            System.out.println((indice - 1) + " -- " + pr.toString());
                        }
                        break;
                    default:
                        System.out.println("esa opcion no existe");
                        break;
                }
                break;
            case 6:
                System.out.println("Saliendo...");
                break;
            default:
                break;
        }




    }while (menuopc != 6);


}
public Profesor profesorDatos(Scanner lr){
    System.out.println("++++DATOS DEL PROFESOR++++");
    System.out.print("dame el nombre: ");
    nombre = lr.nextLine();

    System.out.print("dame el apellido parterno: ");
    a_paterno = lr.nextLine();

    System.out.print("dame el apellido materno: ");
    a_materno = lr.nextLine();

    System.out.print("dame la edad: ");
    edad = lr.nextInt();
    lr.nextLine();

    System.out.print("sexo: ");
    sexo = lr.nextLine();

    System.out.print("correo: ");
    correo = lr.nextLine();

    System.out.print("telefono: ");
    telefono = lr.nextLine();

    System.out.print("especialidad: ");
    especialidad = lr.nextLine();

    return new Profesor(nombre,a_paterno,a_materno,edad,sexo,correo,telefono,especialidad);
}

public Alumno alumnoDatos(Scanner lr){
    System.out.println("++++DATOS DEL ALUMNO++++");
    System.out.print("dame el nombre: ");
    nombre = lr.nextLine();

    System.out.print("dame el apellido parterno: ");
    a_paterno = lr.nextLine();

    System.out.print("dame el apellido materno: ");
    a_materno = lr.nextLine();

    System.out.print("dame la edad: ");
    edad = lr.nextInt();
    lr.nextLine();

    System.out.print("sexo: ");
    sexo = lr.nextLine();

    System.out.print("correo: ");
    correo = lr.nextLine();

    System.out.print("telefono: ");
    telefono = lr.nextLine();

    System.out.print("matricula: ");
    matricula = lr.nextLine();

    return new Alumno(nombre,a_paterno,a_materno,edad,sexo,correo,telefono,matricula);
}
