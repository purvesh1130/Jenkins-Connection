import java.util.Objects;

class MusicSystem
{
   boolean play;
   boolean pause;
   boolean resume; 
   
   public MusicSystem(boolean play,boolean pause,boolean resume)
   {
    this.play=play;
    this.pause=pause;
    this.resume=resume;
   }

   public String toString()
   {
    return "Play="+play+" Pause="+pause+" Resume="+resume;
   }

   public boolean equals(Object obj)
   {
    if(this==obj)return true;
    if(obj==null)return false;
    if(getClass()!=obj.getClass())return false;

    // Employee other=(Employee)obj;
    // return Objects.equals(name, othe r.name);
   }
}

class Demo5
{
    public static void main(String[] args) {
        
    }
}