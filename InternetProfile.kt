fun main() {    
    val amanda = Person("Amanda", 33, "play tennis", null)
    val atiqah = Person("Atiqah", 28, "climb", amanda)
    
    amanda.showProfile()
    atiqah.showProfile()
}


class Person(val name: String, val age: Int, val hobby: String?, val referrer: Person?) {
    fun showProfile() {
        val hobbyText = if(hobby != null) { "Likes to $hobby" } else "No hobbies listed"
        val referrerText = if (referrer != null) {
            "Has a referrer named ${referrer.name}, who ${
                if(referrer.hobby != null) "likes to play ${referrer.hobby}" 
                else "has no hobbies listed"
            }"
        } else {
            "Doesen't have a referror"
        }

        println("Name: $name")
        println("Age: $age")
        println("$hobbyText. $referrerText.")
    }
}