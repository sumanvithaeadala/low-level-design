package org.SOLIDPrinciples.ISP.BadCode;

public class Document {

    private String documentName;
    private String docPath;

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
