package ma.ensaa;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class EtatTransitionManager {

    private final List<Transition> transitions;

    private EtatTransitionManager(List<Transition> transitions) {
        this.transitions = transitions;
    }

    public void check(Compte compte) throws NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException {
        for(Transition transition : transitions) {
            if(transition.getFrom().isInstance(compte.getEtat()) && transition.getP().test(compte)) {
                compte.setEtat(transition.getTo().getConstructor().newInstance());
                return;
            }
        }
    }

    public static class Builder{
        private final List<Transition> transitions = new ArrayList<>();

        public Builder addTransition(Class<? extends Etat> from ,Class<? extends Etat> to , Predicate<Compte> p){
            this.transitions.add(new Transition(from,to,p));
            return this;
        }

        public EtatTransitionManager build(){
            return new EtatTransitionManager(transitions);
        }
    }
}
