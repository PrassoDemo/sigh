package norswap.sigh.ast;

import norswap.autumn.positions.Span;
import norswap.utils.Util;
import java.util.ArrayList;
import java.util.List;

/** AST node for enum declarations: `enum Name { A, B, C }` */
public final class EnumDeclarationNode extends DeclarationNode
{
    public final String name;
    public final List<EnumVariantDeclarationNode> variants;

    @SuppressWarnings("unchecked")
    public EnumDeclarationNode (Span span, Object name, Object variants) {
        super(span);
        this.name = Util.cast(name, String.class);

        List<String> names = Util.cast(variants, List.class);
        this.variants = new ArrayList<>();
        for (String v: names)
            this.variants.add(new EnumVariantDeclarationNode(span, v, this));
    }

    @Override public String name () {
        return name;
    }

    @Override public String contents () {
        return "enum " + name;
    }

    @Override public String declaredThing () {
        return "enum";
    }
}
