open class Phone(var isScreenLightOn: Boolean = false){
    open fun switchOn() {
        isScreenLightOn = true
    }
    
    fun switchOff() {
        isScreenLightOn = false
    }
    
    fun checkPhoneScreenLight() {
        val phoneScreenLight = if (isScreenLightOn) "on" else "off"
        println("The phone screen's light is $phoneScreenLight.")
    }
}

class FoldablePhone(isScreenLightOn: Boolean = false, var isFolded: Boolean = false) :
    Phone(isScreenLightOn = isScreenLightOn){
    
    override fun switchOn() {
        isScreenLightOn = if (isFolded) false else true
    }
    fun fold() {
        isFolded = true
        switchOff()
    }

    fun unfold() {
        isFolded = false
    }
}

fun main() {
   val myPhone = FoldablePhone()
    myPhone.switchOn()
    myPhone.checkPhoneScreenLight()

    myPhone.fold()
    myPhone.switchOn()
    myPhone.checkPhoneScreenLight()
}

