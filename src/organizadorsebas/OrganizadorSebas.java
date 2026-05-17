package organizadorsebas;
import java.io.File;



public class OrganizadorSebas {

    public static void main(String[] args) {
        String rutacarpeta = "C:/Users/ADMIN/Downloads";
        
        File carpeta = new File (rutacarpeta);
        if (carpeta.exists()&& carpeta.isDirectory()){
            System.out.println("--------escanenado la carpeta de descargas-------");
            
            File carpetadocx = new File(rutacarpeta + "/Documentos");
            File carpetaapp = new File(rutacarpeta + "/Instaladores");
            File carpetafotos = new File(rutacarpeta + "/Imagenes");
            
            if(!carpetadocx.exists()) carpetadocx.mkdir();
            if(!carpetaapp.exists()) carpetaapp.mkdir();
            if(!carpetafotos.exists()) carpetafotos.mkdir();
            
            File[] listaarchivos = carpeta.listFiles();
            
            for (int i = 0; i<listaarchivos.length ;i++){
                if (listaarchivos[i].isFile()){
                    String nombrecorto = listaarchivos[i].getName().toLowerCase();
                    
                    if(nombrecorto.endsWith(".pdf")|| nombrecorto.endsWith(".docx") || nombrecorto.endsWith(".pptx")){
                        File destino = new File(carpetadocx + "/" +listaarchivos[i].getName());
                        listaarchivos[i].renameTo(destino);
                        System.out.println("[DOCUMENTOS---->]" + listaarchivos[i].getName());
                        
                        
                    }else if(nombrecorto.endsWith(".exe") || nombrecorto.endsWith(".msi")){
                        
                        File destino = new File (carpetaapp + "/" + listaarchivos[i].getName());
                        listaarchivos[i].renameTo(destino);
                        System.out.println("[]INSTALADORES---->" + listaarchivos[i].getName());
                        
                        
                    }else if (nombrecorto.endsWith(".png")|| nombrecorto.endsWith(".jpg") || nombrecorto.endsWith(".jpeg")){
                        File destino = new File (carpetafotos+ "/" + listaarchivos[i].getName());
                        listaarchivos[i].renameTo(destino);
                        System.out.println("[IMAGEES]" + listaarchivos[i].getName() );
                    }else{
                        System.out.println("[OTROS---->]");
                        
                    }
                }
            }
            System.out.println("-----descargar limpias-----");
            
            
        }else{
            System.out.println("la ruta no  existe o tiene otro nombre");
        }
        
    }   
    
}
