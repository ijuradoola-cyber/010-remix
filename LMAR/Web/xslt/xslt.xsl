<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">

<xsl:output method="html" encoding="UTF-8" indent="yes"/>

<xsl:template match="/">
<html>
<head>
    <title>Consultas</title>
    <style>
        body {
            font-family: Georgia, serif;
            background-color: #f5e6c8;
            margin: 0;
            padding: 20px;
        }

        h1 {
            background-color: #1a6b8e;
            color: #ffffff;
            text-align: center;
            padding: 20px;
            margin: 0 0 20px 0;
        }
        
        .hiz {
            background-color: white;
            padding: 3px 7px;
            border-radius: 5px;
            cursor: pointer;
            transition: 0.5s;

            width: fit-content;
            margin: 0 auto 20px;
            text-align: center;
        }

        .hiz:hover {
            background-color: #2596be;
        }

        .hiz a {
            text-decoration: none;
            color: black;
        }

        .hiz a:hover {
            color: white;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            background-color: #ffffff;
        }

        th {
            background-color: #2ec4b6;
            color: #ffffff;
            padding: 10px;
            border: 1px solid #1a6b8e;
        }

        td {
            padding: 10px;
            border: 1px solid #1a6b8e;
            text-align: center;
        }

        tr:nth-child(even) {
            background-color: #cfeef0;
        }

        tr:nth-child(odd) {
            background-color: #ffffff;
        }

        .footer {
            text-align: center;
            margin-top: 20px;
            color: #1a6b8e;
            font-style: italic;
        }
    </style>
</head>
<body>
    
    <div class="hiz"><a href="../html/registro.html">Registro</a></div>
    <h1>Bermeoko Udala - Consultas </h1> 

    <table>
        <tr>
            <th>Kodea</th>
            <th>Hizkuntza</th>
            <th>Data</th>
            <th>Gaia</th>
            <th>Mota</th>
        </tr>

        <xsl:for-each select="consultas/consulta">
            <tr>
                <td><xsl:value-of select="@cod"/></td>
                <td><xsl:value-of select="idioma"/></td>
                <td><xsl:value-of select="fecha"/></td>
                <td><xsl:value-of select="tema"/></td>
                <td><xsl:value-of select="tipo"/></td>
            </tr>
        </xsl:for-each>
    </table>

</body>
</html>
</xsl:template>

</xsl:stylesheet>
