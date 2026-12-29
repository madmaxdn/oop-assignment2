public class Coach {
    private String name;
    private int experience;
    public Coach(String name,int experience){
        setName(name);
        setExperience(experience);
    }
    public void setName(String name){
        if(name==null||name.isBlank()){
            throw new IllegalArgumentException("Invalid name");
        }
        else{this.name=name;}
    }
    public void setExperience(int experience){
        if(experience<0||experience>60){
            throw new IllegalArgumentException("Invalid experience");
        }
        else{this.experience=experience;}
        }
        public String getName(){
        return name;}

        public int getExperience(){
        return experience ;
        }
        @Override
    public String toString(){
        return "Coach: "+name+"\nExperience: "+experience;
        }

    }


