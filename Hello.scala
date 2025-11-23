package examples.scala3

class Hello {
  def bar = new Bar()
  def hello: String = bar().bar
}
