package com.meu_app.gerador_contrato.services;

import com.meu_app.gerador_contrato.dto.ContratoRequestDTO;
import com.meu_app.gerador_contrato.model.TipoContrato;
import org.apache.pdfbox.pdmodel.*;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;

@Service
public class ContratoService {

    public byte[] gerarContrato(ContratoRequestDTO dto) {

        if (dto.getTipoContrato() == null) {
            throw new RuntimeException("Tipo de contrato não informado");
        }

        switch (dto.getTipoContrato()) {

            case SERVICO:
                return gerarContratoServico(dto);

            case RECIBO:
                return gerarRecibo(dto);


            case ALUGUEL:
                return gerarContratoAluguel(dto);

            default:
                throw new RuntimeException("Tipo de contrato inválido");
        }
    }

    // =========================
    // 📄 CONTRATO DE SERVIÇO
    // =========================
    private byte[] gerarContratoServico(ContratoRequestDTO dto) {

        try (PDDocument document = new PDDocument();
             ByteArrayOutputStream out = new ByteArrayOutputStream()) {

            PDPage page = new PDPage();
            document.addPage(page);

            PDPageContentStream content = new PDPageContentStream(document, page);

            float margin = 50;
            float yStart = 700;

            // Título
            content.beginText();
            content.setFont(PDType1Font.HELVETICA_BOLD, 16);
            content.newLineAtOffset(120, yStart);
            content.showText("CONTRATO DE PRESTAÇÃO DE SERVIÇOS");
            content.endText();

            // Conteúdo
            content.beginText();
            content.setFont(PDType1Font.HELVETICA, 12);
            content.setLeading(18f);
            content.newLineAtOffset(margin, yStart - 50);

            content.showText("Pelo presente instrumento particular, as partes:");
            content.newLine();
            content.newLine();

            content.showText("Contratante: " + dto.getContratante());
            content.newLine();

            content.showText("Contratado: " + dto.getContratado());
            content.newLine();
            content.newLine();

            content.showText("Resolvem celebrar o presente contrato mediante as seguintes condições:");
            content.newLine();
            content.newLine();

            content.showText("1. Objeto do contrato:");
            content.newLine();
            content.showText("Prestação de serviço de " + dto.getServico());
            content.newLine();
            content.newLine();

            content.showText("2. Valor:");
            content.newLine();
            content.showText("O valor acordado é de " + dto.getValor());
            content.newLine();
            content.newLine();

            content.showText("3. Data:");
            content.newLine();
            content.showText("Firmado em " + dto.getData());
            content.newLine();
            content.newLine();
            content.newLine();

            content.showText("______________________________");
            content.newLine();
            content.showText(dto.getContratante());
            content.newLine();
            content.newLine();

            content.showText("______________________________");
            content.newLine();
            content.showText(dto.getContratado());

            content.endText();
            content.close();

            document.save(out);
            return out.toByteArray();

        } catch (Exception e) {
            throw new RuntimeException("Erro ao gerar contrato de serviço", e);
        }
    }

    // =========================
    // 🧾 RECIBO
    // =========================
    private byte[] gerarRecibo(ContratoRequestDTO dto) {

        try (PDDocument document = new PDDocument();
             ByteArrayOutputStream out = new ByteArrayOutputStream()) {

            PDPage page = new PDPage();
            document.addPage(page);

            PDPageContentStream content = new PDPageContentStream(document, page);

            // Título
            content.beginText();
            content.setFont(PDType1Font.HELVETICA_BOLD, 16);
            content.newLineAtOffset(200, 700);
            content.showText("RECIBO");
            content.endText();

            // Conteúdo
            content.beginText();
            content.setFont(PDType1Font.HELVETICA, 12);
            content.setLeading(18f);
            content.newLineAtOffset(50, 600);

            content.showText("Recebi de " + dto.getContratante());
            content.newLine();

            content.showText("A quantia de " + dto.getValor());
            content.newLine();

            content.showText("Referente ao serviço de " + dto.getServico());
            content.newLine();
            content.newLine();

            content.showText("Data: " + dto.getData());
            content.newLine();
            content.newLine();
            content.newLine();

            content.showText("______________________________");
            content.newLine();
            content.showText(dto.getContratado());

            content.endText();
            content.close();

            document.save(out);
            return out.toByteArray();

        } catch (Exception e) {
            throw new RuntimeException("Erro ao gerar recibo", e);
        }
    }

    private byte[] gerarContratoAluguel(ContratoRequestDTO dto) {

        try (PDDocument document = new PDDocument();
             ByteArrayOutputStream out = new ByteArrayOutputStream()) {

            PDPage page = new PDPage();
            document.addPage(page);

            PDPageContentStream content = new PDPageContentStream(document, page);

            float margin = 50;
            float yStart = 700;

            // =========================
            // TÍTULO
            // =========================
            content.beginText();
            content.setFont(PDType1Font.HELVETICA_BOLD, 16);
            content.newLineAtOffset(100, yStart);
            content.showText("CONTRATO DE LOCAÇÃO DE IMÓVEL");
            content.endText();

            // =========================
            // CONTEÚDO
            // =========================
            content.beginText();
            content.setFont(PDType1Font.HELVETICA, 12);
            content.setLeading(16f);
            content.newLineAtOffset(margin, yStart - 50);

            content.showText("LOCADOR: " + dto.getContratante());
            content.newLine();

            content.showText("LOCATÁRIO: " + dto.getContratado());
            content.newLine();
            content.newLine();

            content.showText("As partes acima identificadas têm entre si justo e contratado o seguinte:");
            content.newLine();
            content.newLine();

            // CLÁUSULA 1
            content.setFont(PDType1Font.HELVETICA_BOLD, 12);
            content.showText("CLÁUSULA 1 – OBJETO");
            content.newLine();

            content.setFont(PDType1Font.HELVETICA, 12);
            content.showText("O presente contrato tem como objeto a locação do imóvel situado em:");
            content.newLine();
            content.showText(dto.getServico());
            content.newLine();
            content.newLine();

            // CLÁUSULA 2
            content.setFont(PDType1Font.HELVETICA_BOLD, 12);
            content.showText("CLÁUSULA 2 – FINALIDADE");
            content.newLine();

            content.setFont(PDType1Font.HELVETICA, 12);
            content.showText("O imóvel será utilizado exclusivamente para fins residenciais.");
            content.newLine();
            content.newLine();

            // CLÁUSULA 3
            content.setFont(PDType1Font.HELVETICA_BOLD, 12);
            content.showText("CLÁUSULA 3 – PRAZO");
            content.newLine();

            content.setFont(PDType1Font.HELVETICA, 12);
            content.showText("O prazo da locação será de 12 meses, iniciando-se em:");
            content.newLine();
            content.showText(dto.getData());
            content.newLine();
            content.newLine();

            // CLÁUSULA 4
            content.setFont(PDType1Font.HELVETICA_BOLD, 12);
            content.showText("CLÁUSULA 4 – VALOR DO ALUGUEL");
            content.newLine();

            content.setFont(PDType1Font.HELVETICA, 12);
            content.showText("O LOCATÁRIO pagará ao LOCADOR o valor mensal de:");
            content.newLine();
            content.showText(dto.getValor());
            content.newLine();
            content.showText("Pagamento até o dia 05 de cada mês.");
            content.newLine();
            content.newLine();

            // CLÁUSULA 5
            content.setFont(PDType1Font.HELVETICA_BOLD, 12);
            content.showText("CLÁUSULA 5 – ENCARGOS");
            content.newLine();

            content.setFont(PDType1Font.HELVETICA, 12);
            content.showText("Ficam a cargo do LOCATÁRIO as despesas de água, luz, condomínio e demais taxas.");
            content.newLine();
            content.newLine();

            // CLÁUSULA 6
            content.setFont(PDType1Font.HELVETICA_BOLD, 12);
            content.showText("CLÁUSULA 6 – CONSERVAÇÃO");
            content.newLine();

            content.setFont(PDType1Font.HELVETICA, 12);
            content.showText("O LOCATÁRIO se compromete a conservar o imóvel e devolvê-lo nas mesmas condições.");
            content.newLine();
            content.newLine();

            // CLÁUSULA 7
            content.setFont(PDType1Font.HELVETICA_BOLD, 12);
            content.showText("CLÁUSULA 7 – RESCISÃO");
            content.newLine();

            content.setFont(PDType1Font.HELVETICA, 12);
            content.showText("O descumprimento das cláusulas poderá resultar na rescisão do contrato.");
            content.newLine();
            content.showText("Aviso prévio de 30 dias.");
            content.newLine();
            content.newLine();

            // CLÁUSULA 8
            content.setFont(PDType1Font.HELVETICA_BOLD, 12);
            content.showText("CLÁUSULA 8 – MULTA");
            content.newLine();

            content.setFont(PDType1Font.HELVETICA, 12);
            content.showText("Em caso de rescisão antecipada, será aplicada multa proporcional.");
            content.newLine();
            content.newLine();

            // CLÁUSULA 9
            content.setFont(PDType1Font.HELVETICA_BOLD, 12);
            content.showText("CLÁUSULA 9 – FORO");
            content.newLine();

            content.setFont(PDType1Font.HELVETICA, 12);
            content.showText("Fica eleito o foro da comarca do imóvel para dirimir quaisquer dúvidas.");
            content.newLine();
            content.newLine();
            content.newLine();

            // ASSINATURAS
            content.showText("__________________________________");
            content.newLine();
            content.showText(dto.getContratante());
            content.newLine();
            content.newLine();

            content.showText("__________________________________");
            content.newLine();
            content.showText(dto.getContratado());

            content.endText();
            content.close();

            document.save(out);
            return out.toByteArray();

        } catch (Exception e) {
            throw new RuntimeException("Erro ao gerar contrato de aluguel", e);
        }
    }
}