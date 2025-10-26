fun main() {
    var celsius: Double = 27.0
    var kelvin: Double = 350.0
    var fahrenheit: Double = 10.0

    var celsiusToKelvin: (Double) -> Double = { c -> 9.0 / 5.0 * c + 32.0 }
    var KelvinToCelsius: (Double) -> Double = { k -> k - 273.15  }
    var FahrenheitToKelvin: (Double) -> Double = { f -> 5.0 / 9.0 * (f - 32.0) + 273.15 }

    printFinalTemperature(celsius, "Celsius", "Fahrenheit", celsiusToKelvin)
    printFinalTemperature(kelvin, "Kelvin", "Celsius", KelvinToCelsius)
    printFinalTemperature(fahrenheit, "Fahrenheit", "Kelvin", FahrenheitToKelvin)
}

fun printFinalTemperature(
    initialMeasurement: Double, 
    initialUnit: String, 
    finalUnit: String, 
    conversionFormula: (Double) -> Double
) {
    val finalMeasurement = String.format("%.2f", conversionFormula(initialMeasurement)) // two decimal places
    println("$initialMeasurement degrees $initialUnit is $finalMeasurement degrees $finalUnit.")
}