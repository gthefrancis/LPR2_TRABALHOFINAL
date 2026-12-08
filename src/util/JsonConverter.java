package util;

import model.Aluno;

/**
 * Converte objetos Aluno para representação em texto no formato JSON.
 */
public final class JsonConverter {

    private JsonConverter() {
    }

    /**
     * Converte um objeto Aluno em uma string JSON formatada.
     */
    public static String toJson(Aluno aluno) {
        if (aluno == null) {
            return "null";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("{\n");
        sb.append("  \"nome\": ").append(formatarStringJson(aluno.getNome())).append(",\n");
        sb.append("  \"idade\": ").append(aluno.getIdade()).append(",\n");
        sb.append("  \"peso\": ").append(aluno.getPeso()).append(",\n");
        sb.append("  \"altura\": ").append(aluno.getAltura()).append(",\n");
        sb.append("  \"objetivo\": ").append(formatarStringJson(aluno.getObjetivo())).append("\n");
        sb.append("}");
        return sb.toString();
    }

    private static String formatarStringJson(String valor) {
        if (valor == null) {
            return "null";
        }
        StringBuilder escaped = new StringBuilder("\"");
        for (int i = 0; i < valor.length(); i++) {
            char c = valor.charAt(i);
            switch (c) {
                case '\\':
                    escaped.append("\\\\");
                    break;
                case '"':
                    escaped.append("\\\"");
                    break;
                case '\n':
                    escaped.append("\\n");
                    break;
                case '\r':
                    escaped.append("\\r");
                    break;
                case '\t':
                    escaped.append("\\t");
                    break;
                case '\b':
                    escaped.append("\\b");
                    break;
                case '\f':
                    escaped.append("\\f");
                    break;
                default:
                    escaped.append(c);
                    break;
            }
        }
        escaped.append('"');
        return escaped.toString();
    }
}
