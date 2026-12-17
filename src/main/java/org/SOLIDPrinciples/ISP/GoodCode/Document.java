package org.SOLIDPrinciples.ISP.GoodCode;

public class Document {

    private String documentName;
    private String docPath;

    public Document(String documentName, String docPath) {
        this.documentName = documentName;
        this.docPath = docPath;
    }

    public void setDocumentName(String documentName) {
        this.documentName = documentName;
    }

    public void setDocPath(String docPath) {
        this.docPath = docPath;
    }

    public String getDocumentName() {
        return documentName;
    }

    public String getDocPath() {
        return docPath;
    }
}
