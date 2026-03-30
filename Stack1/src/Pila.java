import java.util.Stack;
public class Pila {
    private Stack<Publicacion> obj;

    public Pila(){
        obj=new Stack<>();
    }

    public void push(Publicacion dato){
        obj.push(dato);
    }

    public Publicacion pop()throws Exception{
        if(obj.isEmpty())
            throw new Exception("No existen elementos en la pila");
        return obj.pop();
    }

    public Publicacion peek() throws Exception{
        if(obj.isEmpty())
            throw new Exception("No existen elementos en la pila");
        return obj.peek();
    }

    public String ListarTodos(){
        String resuldato="";

        for (int i= obj.size()-1;i>=0;i--){
            resuldato+=obj.get(i).toString();
        }
        return resuldato.length()!=0?resuldato:"No hay elementos";
    }
}
