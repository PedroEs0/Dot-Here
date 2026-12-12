# -*- coding: utf-8 -*-
import zipfile
import html
import os

def escape_xml(s):
    if s is None:
        return ""
    return html.escape(str(s))

class DocxBuilder:
    def __init__(self):
        self.body_elements = []

    def add_title(self, text):
        # Título centrado, 14pt, negrita, Times New Roman
        t = escape_xml(text)
        xml = f"""<w:p>
  <w:pPr>
    <w:jc w:val="center"/>
    <w:spacing w:before="360" w:after="360" w:line="240" w:lineRule="auto"/>
  </w:pPr>
  <w:r>
    <w:rPr>
      <w:rFonts w:ascii="Times New Roman" w:hAnsi="Times New Roman"/>
      <w:b/>
      <w:sz w:val="28"/>
      <w:szCs w:val="28"/>
    </w:rPr>
    <w:t>{t}</w:t>
  </w:r>
</w:p>"""
        self.body_elements.append(xml)

    def add_subtitle(self, text, bold=True):
        t = escape_xml(text)
        b_tag = "<w:b/>" if bold else ""
        xml = f"""<w:p>
  <w:pPr>
    <w:jc w:val="center"/>
    <w:spacing w:before="120" w:after="120" w:line="240" w:lineRule="auto"/>
  </w:pPr>
  <w:r>
    <w:rPr>
      <w:rFonts w:ascii="Times New Roman" w:hAnsi="Times New Roman"/>
      {b_tag}
      <w:sz w:val="24"/>
      <w:szCs w:val="24"/>
    </w:rPr>
    <w:t>{t}</w:t>
  </w:r>
</w:p>"""
        self.body_elements.append(xml)

    def add_page_break(self):
        xml = """<w:p><w:r><w:br w:type="page"/></w:r></w:p>"""
        self.body_elements.append(xml)

    def add_heading_1(self, text):
        t = escape_xml(text)
        xml = f"""<w:p>
  <w:pPr>
    <w:jc w:val="center"/>
    <w:spacing w:before="360" w:after="240" w:line="240" w:lineRule="auto"/>
  </w:pPr>
  <w:r>
    <w:rPr>
      <w:rFonts w:ascii="Times New Roman" w:hAnsi="Times New Roman"/>
      <w:b/>
      <w:sz w:val="24"/>
      <w:szCs w:val="24"/>
    </w:rPr>
    <w:t>{t}</w:t>
  </w:r>
</w:p>"""
        self.body_elements.append(xml)

    def add_heading_2(self, text):
        t = escape_xml(text)
        xml = f"""<w:p>
  <w:pPr>
    <w:jc w:val="left"/>
    <w:spacing w:before="240" w:after="120" w:line="240" w:lineRule="auto"/>
  </w:pPr>
  <w:r>
    <w:rPr>
      <w:rFonts w:ascii="Times New Roman" w:hAnsi="Times New Roman"/>
      <w:b/>
      <w:sz w:val="24"/>
      <w:szCs w:val="24"/>
    </w:rPr>
    <w:t>{t}</w:t>
  </w:r>
</w:p>"""
        self.body_elements.append(xml)

    def add_heading_3(self, text):
        t = escape_xml(text)
        xml = f"""<w:p>
  <w:pPr>
    <w:jc w:val="left"/>
    <w:spacing w:before="180" w:after="80" w:line="240" w:lineRule="auto"/>
  </w:pPr>
  <w:r>
    <w:rPr>
      <w:rFonts w:ascii="Times New Roman" w:hAnsi="Times New Roman"/>
      <w:b/>
      <w:sz w:val="22"/>
      <w:szCs w:val="22"/>
    </w:rPr>
    <w:t>{t}</w:t>
  </w:r>
</w:p>"""
        self.body_elements.append(xml)

    def add_paragraph(self, text, bold_prefix=None, italic=False, justify=True):
        jc_val = "both" if justify else "left"
        r_runs = []
        if bold_prefix:
            bp = escape_xml(bold_prefix)
            r_runs.append(f"""<w:r>
    <w:rPr>
      <w:rFonts w:ascii="Times New Roman" w:hAnsi="Times New Roman"/>
      <w:b/>
      <w:sz w:val="24"/>
      <w:szCs w:val="24"/>
    </w:rPr>
    <w:t xml:space="preserve">{bp} </w:t>
  </w:r>""")
        t = escape_xml(text)
        i_tag = "<w:i/>" if italic else ""
        r_runs.append(f"""<w:r>
    <w:rPr>
      <w:rFonts w:ascii="Times New Roman" w:hAnsi="Times New Roman"/>
      {i_tag}
      <w:sz w:val="24"/>
      <w:szCs w:val="24"/>
    </w:rPr>
    <w:t xml:space="preserve">{t}</w:t>
  </w:r>""")
        runs_xml = "\n".join(r_runs)
        xml = f"""<w:p>
  <w:pPr>
    <w:jc w:val="{jc_val}"/>
    <w:spacing w:before="60" w:after="120" w:line="240" w:lineRule="auto"/>
  </w:pPr>
  {runs_xml}
</w:p>"""
        self.body_elements.append(xml)

    def add_bullet(self, text):
        t = escape_xml(text)
        xml = f"""<w:p>
  <w:pPr>
    <w:pStyle w:val="ListParagraph"/>
    <w:ind w:left="720"/>
    <w:jc w:val="both"/>
    <w:spacing w:before="40" w:after="60" w:line="240" w:lineRule="auto"/>
  </w:pPr>
  <w:r>
    <w:rPr>
      <w:rFonts w:ascii="Times New Roman" w:hAnsi="Times New Roman"/>
      <w:sz w:val="24"/>
      <w:szCs w:val="24"/>
    </w:rPr>
    <w:t xml:space="preserve">•  {t}</w:t>
  </w:r>
</w:p>"""
        self.body_elements.append(xml)

    def add_numbered_item(self, num_str, text):
        ns = escape_xml(num_str)
        t = escape_xml(text)
        xml = f"""<w:p>
  <w:pPr>
    <w:ind w:left="720"/>
    <w:jc w:val="both"/>
    <w:spacing w:before="40" w:after="60" w:line="240" w:lineRule="auto"/>
  </w:pPr>
  <w:r>
    <w:rPr>
      <w:rFonts w:ascii="Times New Roman" w:hAnsi="Times New Roman"/>
      <w:b/>
      <w:sz w:val="24"/>
      <w:szCs w:val="24"/>
    </w:rPr>
    <w:t xml:space="preserve">{ns}.  </w:t>
  </w:r>
  <w:r>
    <w:rPr>
      <w:rFonts w:ascii="Times New Roman" w:hAnsi="Times New Roman"/>
      <w:sz w:val="24"/>
      <w:szCs w:val="24"/>
    </w:rPr>
    <w:t>{t}</w:t>
  </w:r>
</w:p>"""
        self.body_elements.append(xml)

    def add_figure_marker(self, fig_num, title, panels=None, location=None, caption=None):
        fn = escape_xml(fig_num)
        ti = escape_xml(title)
        
        box_lines = []
        box_lines.append("[MARCADOR DE IMAGEN / CAPTURA DE PANTALLA]")
        if panels:
            for p in panels:
                box_lines.append(p)
        
        lines_xml = "".join([f"<w:t>{escape_xml(l)}</w:t><w:br/>" for l in box_lines])
        
        xml = f"""<w:p>
  <w:pPr>
    <w:jc w:val="center"/>
    <w:spacing w:before="180" w:after="60"/>
  </w:pPr>
  <w:r>
    <w:rPr>
      <w:rFonts w:ascii="Times New Roman" w:hAnsi="Times New Roman"/>
      <w:b/>
      <w:sz w:val="22"/>
    </w:rPr>
    <w:t>Figura {fn}. {ti}</w:t>
  </w:r>
</w:p>
<w:tbl>
  <w:tblPr>
    <w:tblW w:w="8500" w:type="dxa"/>
    <w:jc w:val="center"/>
    <w:tblBorders>
      <w:top w:val="single" w:sz="6" w:space="0" w:color="7F7F7F"/>
      <w:left w:val="single" w:sz="6" w:space="0" w:color="7F7F7F"/>
      <w:bottom w:val="single" w:sz="6" w:space="0" w:color="7F7F7F"/>
      <w:right w:val="single" w:sz="6" w:space="0" w:color="7F7F7F"/>
    </w:tblBorders>
  </w:tblPr>
  <w:tr>
    <w:tc>
      <w:tcPr>
        <w:tcW w:w="8500" w:type="dxa"/>
        <w:shd w:val="clear" w:color="auto" w:fill="F2F2F2"/>
        <w:tcMar>
          <w:top w:w="160" w:type="dxa"/>
          <w:left w:w="240" w:type="dxa"/>
          <w:bottom w:w="160" w:type="dxa"/>
          <w:right w:w="240" w:type="dxa"/>
        </w:tcMar>
      </w:tcPr>
      <w:p>
        <w:pPr>
          <w:jc w:val="center"/>
        </w:pPr>
        <w:r>
          <w:rPr>
            <w:rFonts w:ascii="Consolas" w:hAnsi="Consolas"/>
            <w:sz w:val="20"/>
            <w:color w:val="333333"/>
          </w:rPr>
          {lines_xml}
        </w:r>
      </w:p>
    </w:tc>
  </w:tr>
</w:tbl>
<w:p>
  <w:pPr>
    <w:jc w:val="center"/>
    <w:spacing w:before="60" w:after="180"/>
  </w:pPr>
  <w:r>
    <w:rPr>
      <w:rFonts w:ascii="Times New Roman" w:hAnsi="Times New Roman"/>
      <w:i/>
      <w:sz w:val="20"/>
    </w:rPr>
    <w:t>Figura {fn}. {escape_xml(caption or ti)}</w:t>
  </w:r>
</w:p>"""
        self.body_elements.append(xml)

    def add_table(self, title, headers, rows, col_widths=None):
        ti = escape_xml(title)
        
        p_title = f"""<w:p>
  <w:pPr>
    <w:jc w:val="left"/>
    <w:spacing w:before="180" w:after="60"/>
  </w:pPr>
  <w:r>
    <w:rPr>
      <w:rFonts w:ascii="Times New Roman" w:hAnsi="Times New Roman"/>
      <w:b/>
      <w:sz w:val="22"/>
    </w:rPr>
    <w:t>{ti}</w:t>
  </w:r>
</w:p>"""
        
        num_cols = len(headers)
        if not col_widths:
            w_each = 8500 // num_cols
            col_widths = [w_each] * num_cols

        hdr_cells = []
        for i, h in enumerate(headers):
            th = escape_xml(h)
            cw = col_widths[i]
            hdr_cells.append(f"""<w:tc>
  <w:tcPr>
    <w:tcW w:w="{cw}" w:type="dxa"/>
    <w:shd w:val="clear" w:color="auto" w:fill="E0E0E0"/>
    <w:tcMar>
      <w:top w:w="120" w:type="dxa"/><w:left w:w="160" w:type="dxa"/>
      <w:bottom w:w="120" w:type="dxa"/><w:right w:w="160" w:type="dxa"/>
    </w:tcMar>
  </w:tcPr>
  <w:p>
    <w:pPr><w:jc w:val="center"/></w:pPr>
    <w:r>
      <w:rPr>
        <w:rFonts w:ascii="Times New Roman" w:hAnsi="Times New Roman"/>
        <w:b/><w:sz w:val="20"/>
      </w:rPr>
      <w:t>{th}</w:t>
    </w:r>
  </w:p>
</w:tc>""")
        
        hdr_row = f"<w:tr>{''.join(hdr_cells)}</w:tr>"
        
        data_rows = []
        for r in rows:
            r_cells = []
            for i, c in enumerate(r):
                tc = escape_xml(c)
                cw = col_widths[i]
                r_cells.append(f"""<w:tc>
  <w:tcPr>
    <w:tcW w:w="{cw}" w:type="dxa"/>
    <w:tcMar>
      <w:top w:w="80" w:type="dxa"/><w:left w:w="140" w:type="dxa"/>
      <w:bottom w:w="80" w:type="dxa"/><w:right w:w="140" w:type="dxa"/>
    </w:tcMar>
  </w:tcPr>
  <w:p>
    <w:pPr><w:jc w:val="left"/></w:pPr>
    <w:r>
      <w:rPr>
        <w:rFonts w:ascii="Times New Roman" w:hAnsi="Times New Roman"/>
        <w:sz w:val="20"/>
      </w:rPr>
      <w:t>{tc}</w:t>
    </w:r>
  </w:p>
</w:tc>""")
            data_rows.append(f"<w:tr>{''.join(r_cells)}</w:tr>")

        tbl_xml = f"""<w:tbl>
  <w:tblPr>
    <w:tblW w:w="8500" w:type="dxa"/>
    <w:jc w:val="center"/>
    <w:tblBorders>
      <w:top w:val="single" w:sz="6" w:space="0" w:color="000000"/>
      <w:bottom w:val="single" w:sz="6" w:space="0" w:color="000000"/>
      <w:insideH w:val="single" w:sz="4" w:space="0" w:color="CCCCCC"/>
    </w:tblBorders>
  </w:tblPr>
  {hdr_row}
  {''.join(data_rows)}
</w:tbl>"""
        self.body_elements.append(p_title)
        self.body_elements.append(tbl_xml)

    def add_equation(self, eq_text, num_str):
        eq = escape_xml(eq_text)
        ns = escape_xml(num_str)
        xml = f"""<w:tbl>
  <w:tblPr>
    <w:tblW w:w="8500" w:type="dxa"/>
    <w:jc w:val="center"/>
    <w:tblBorders>
      <w:top w:val="none"/>
      <w:left w:val="none"/>
      <w:bottom w:val="none"/>
      <w:right w:val="none"/>
      <w:insideH w:val="none"/>
      <w:insideV w:val="none"/>
    </w:tblBorders>
  </w:tblPr>
  <w:tr>
    <w:tc>
      <w:tcPr><w:tcW w:w="7500" w:type="dxa"/></w:tcPr>
      <w:p>
        <w:pPr><w:jc w:val="center"/></w:pPr>
        <w:r>
          <w:rPr>
            <w:rFonts w:ascii="Times New Roman" w:hAnsi="Times New Roman"/>
            <w:i/><w:sz w:val="24"/>
          </w:rPr>
          <w:t>{eq}</w:t>
        </w:r>
      </w:p>
    </w:tc>
    <w:tc>
      <w:tcPr><w:tcW w:w="1000" w:type="dxa"/></w:tcPr>
      <w:p>
        <w:pPr><w:jc w:val="right"/></w:pPr>
        <w:r>
          <w:rPr>
            <w:rFonts w:ascii="Times New Roman" w:hAnsi="Times New Roman"/>
            <w:sz w:val="24"/>
          </w:rPr>
          <w:t>({ns})</w:t>
        </w:r>
      </w:p>
    </w:tc>
  </w:tr>
</w:tbl>"""
        self.body_elements.append(xml)

    def add_code_block(self, code_text):
        lines = code_text.splitlines()
        xml_lines = []
        for l in lines:
            tl = escape_xml(l)
            xml_lines.append(f"""<w:p>
  <w:pPr>
    <w:spacing w:before="0" w:after="0" w:line="200" w:lineRule="exact"/>
  </w:pPr>
  <w:r>
    <w:rPr>
      <w:rFonts w:ascii="Consolas" w:hAnsi="Consolas"/>
      <w:sz w:val="18"/>
      <w:szCs w:val="18"/>
    </w:rPr>
    <w:t xml:space="preserve">{tl}</w:t>
  </w:r>
</w:p>""")
        
        content = "".join(xml_lines)
        tbl_xml = f"""<w:tbl>
  <w:tblPr>
    <w:tblW w:w="8500" w:type="dxa"/>
    <w:jc w:val="center"/>
    <w:tblBorders>
      <w:top w:val="single" w:sz="4" w:space="0" w:color="B0B0B0"/>
      <w:left w:val="single" w:sz="4" w:space="0" w:color="B0B0B0"/>
      <w:bottom w:val="single" w:sz="4" w:space="0" w:color="B0B0B0"/>
      <w:right w:val="single" w:sz="4" w:space="0" w:color="B0B0B0"/>
    </w:tblBorders>
  </w:tblPr>
  <w:tr>
    <w:tc>
      <w:tcPr>
        <w:tcW w:w="8500" w:type="dxa"/>
        <w:shd w:val="clear" w:color="auto" w:fill="F8F8F8"/>
        <w:tcMar>
          <w:top w:w="120" w:type="dxa"/><w:left w:w="160" w:type="dxa"/>
          <w:bottom w:w="120" w:type="dxa"/><w:right w:w="160" w:type="dxa"/>
        </w:tcMar>
      </w:tcPr>
      {content}
    </w:tc>
  </w:tr>
</w:tbl>"""
        self.body_elements.append(tbl_xml)

    def save(self, filepath):
        content_types = """<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
<Types xmlns="http://schemas.openxmlformats.org/package/2006/content-types">
  <Default Extension="rels" ContentType="application/vnd.openxmlformats-package.relationships+xml"/>
  <Default Extension="xml" ContentType="application/xml"/>
  <Override PartName="/word/document.xml" ContentType="application/vnd.openxmlformats-officedocument.wordprocessingml.document.main+xml"/>
</Types>"""

        rels = """<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
<Relationships xmlns="http://schemas.openxmlformats.org/package/2006/relationships">
  <Relationship Id="rId1" Type="http://schemas.openxmlformats.org/officeDocument/2006/relationships/officeDocument" Target="word/document.xml"/>
</Relationships>"""

        body_inner = "\n".join(self.body_elements)
        # Márgenes de 2.54 cm = 1440 dxa (en tamaño Carta: 12240 x 15840 dxa)
        sect_pr = """<w:sectPr>
  <w:pgSz w:w="12240" w:h="15840"/>
  <w:pgMar w:top="1440" w:right="1440" w:bottom="1440" w:left="1440" w:header="720" w:footer="720" w:gutter="0"/>
</w:sectPr>"""

        document_xml = f"""<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
<w:document xmlns:w="http://schemas.openxmlformats.org/wordprocessingml/2006/main"
            xmlns:r="http://schemas.openxmlformats.org/officeDocument/2006/relationships">
  <w:body>
    {body_inner}
    {sect_pr}
  </w:body>
</w:document>"""

        with zipfile.ZipFile(filepath, 'w', zipfile.ZIP_DEFLATED) as z:
            z.writestr('[Content_Types].xml', content_types)
            z.writestr('_rels/.rels', rels)
            z.writestr('word/document.xml', document_xml)

print("Builder listo")
