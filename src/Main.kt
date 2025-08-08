enum class Nivel {
    BASICO,
    INTERMEDIARIO,
    AVANCADO
}

data class Usuario(val nome: String);

data class ConteudoEducacional(val nome: String, var horaTotal: Int, var nivel: Nivel);

data class Formacao(val nome: String, var horaTotal: Int, val conteudos: List<ConteudoEducacional>, var nivel: Nivel) {

    val inscritos: MutableList<Usuario> = mutableListOf();

    fun matricular(usuario: Usuario){

        if(!inscritos.contains(usuario)){

            inscritos.add(usuario);
            println("${usuario.nome} inscrito com sucesso na formação '$nome'!")

        } else {

            println("${usuario.nome} já está inscrito na formação '$nome'!")

        }


    }

    fun desmatricular(usuario: Usuario){

        if(inscritos.contains(usuario)) {

            inscritos.remove(usuario);
            println("${usuario.nome} desmatriculado com sucesso da formação '$nome'!")

        } else {

            println("${usuario.nome} não está matriculado na formação '$nome'!")

        }

    }

    fun imprimirInscritos(){

        println("\n----- Inscritos na ${nome} -----\n")

        for(usuario: Usuario in inscritos){

            println("${usuario.nome}")

        }

        println("\n----- Fim -----\n")

    }

}

fun main() {

    val usuarioCaio = Usuario("Caio Santos");
    val usuarioLucas = Usuario("Lucas Rodrigues");
    val usuarioJoao = Usuario("João Victor");

    val cursoBasicoKotlin = ConteudoEducacional("Curso básico de Kotlin", 15, Nivel.BASICO);
    val cursoIntermediarioKotlin = ConteudoEducacional("Curso intermediário de Kotlin", 30, Nivel.INTERMEDIARIO);
    val cursoAvancadoKotlin = ConteudoEducacional("Curso avançado de Kotlin", 45, Nivel.AVANCADO);

    val listaCursos: MutableList<ConteudoEducacional> = mutableListOf(cursoBasicoKotlin, cursoIntermediarioKotlin, cursoAvancadoKotlin);

    val formacao = Formacao("Formação de Kotlin", 90, listaCursos, Nivel.AVANCADO);

    formacao.matricular(usuarioCaio);
    formacao.matricular(usuarioLucas);
    formacao.matricular(usuarioLucas);
    formacao.matricular(usuarioJoao);

    formacao.imprimirInscritos();

    formacao.desmatricular(usuarioCaio);
    formacao.desmatricular(usuarioCaio);

    formacao.imprimirInscritos();

}