import jade.core.Agent;
import jade.core.behaviours.CyclicBehaviour;
import jade.lang.acl.ACLMessage;

public class Agente1 extends Agent{
    @Override
    protected void setup() {
        addBehaviour(new Comportamiento());
    }

    class Comportamiento extends CyclicBehaviour{
        @Override
        public void action() {
            Mensaje.enviarMensaje(getAgent(), "Agente2", "Hola", ACLMessage.INFORM , "AG1-AG2");
        }
    }
}