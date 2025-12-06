package client

import client.weatherApi.CurrentWeather
import client.weatherApi.Utils.*
import client.weatherApi.Forecast
import client.weatherApi.AirPollution
import o1.*

import math.{max, min}
import o1.gui.FontExtensions
import o1.gui.FontExtensions.textPic

import java.util.Calendar





@main def main() =
  EnvironmentApp.start()

class WeatherModel(place: String):

  var now : CurrentWeather.Response = CurrentWeather.getWeatherData(place)

  def update(): Unit =
    now = CurrentWeather.getWeatherData(place)

  def humidity: Int = now.main.humidity


val weather = WeatherModel("Madrid")

object EnvironmentApp extends View(weather, 0.1, "Weather"):
  val response = CurrentWeather.getWeatherData("Otaniemi")
  //Gets temperature and makes pic of it
  val temp = response.main.temp
  val str = FontExtensions.textPic(String.format("%.0f°C", temp))
// Gets weather parameters and chooses png for background
  var weatherparam = response.weather.head.main
  var weatherpic = Pic("icons/empty.png")
  if (weatherparam == "Rain")
    weatherpic = Pic("icons/rain.png")
  else if (weatherparam == "Clouds") weatherpic = Pic("icons/clouds.png")


 //Creates background. Chooses color, if it is dark outside it is blue, else it is light blue
  val width = 500
  val height = 500
  val viewSize = (width, height)
  val uglySun = Pic("icons/ugly-test-sun.png")
  val daytime = response.weather.head.icon.charAt(2)
  var color = if (daytime == 'd') LightSkyBlue else Blue
  val background = rectangle(width, height, color)
//Gets current time and make pic
  val now = Calendar.getInstance()
  val currentMinute = now.get(Calendar.MINUTE)
  val currentHour = now.get(Calendar.HOUR_OF_DAY)
  val time = String.format("%02d:%02d", currentHour, currentMinute)
  val timepic = FontExtensions.textPic(time)

  def makePic =
    //Creates icon using response and add everything to background
    val icon = Pic("icons/" + response.weather.head.icon + ".png")
    background.place(Pic("icons/" + response.weather.head.icon + ".png").scaleTo(300), Pos(260,180)).place(str, Pos(200,300)).place(weatherpic, Pos(0,0)).place(timepic, Pos(200,400))






  override def onTick() = weather.update()

end EnvironmentApp
