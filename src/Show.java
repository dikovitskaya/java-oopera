import java.util.List;

public class Show {
    private String title;
    private int duration;
    private Director director;
    private final List<Actor> listOfActors;

    public Show(String title, int duration, Director director, List<Actor> listOfActors) {
        this.title = title;
        this.duration = duration;
        this.director = director;
        this.listOfActors = listOfActors;
    }

    public void printActorList() {
        for (Actor actor : listOfActors) {
            System.out.println(actor.toString());
        }
    }

    public List<Actor> addActor(Actor actor) {
        if (listOfActors.contains(actor)) {
            System.out.println("Актер с такими данными уже есть - " + actor.toString());
        } else {
            listOfActors.add(actor);
        }
        return listOfActors;
    }

    public void replaceActor(Actor newActor, String surname) {
        for (int i = 0; i < listOfActors.size(); i++) {
            Actor actor = listOfActors.get(i);
            if (actor.getSurname().equals(surname)) {
                listOfActors.set(i, newActor);
                return;
            }
        }
        System.out.println("Актера с такой фамилией: " + surname + " - нет в списке.");
    }
}


