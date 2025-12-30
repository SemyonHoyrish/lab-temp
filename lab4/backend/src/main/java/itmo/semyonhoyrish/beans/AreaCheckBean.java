package itmo.semyonhoyrish.beans;


import itmo.semyonhoyrish.dto.DotDto;
import jakarta.ejb.Stateless;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;


@Stateless
public class AreaCheckBean {

    public boolean check(DotDto dot) {
        BigDecimal x = new BigDecimal(dot.getX());
        BigDecimal y = new BigDecimal(dot.getY());
        BigDecimal r = new BigDecimal(dot.getR());
        BigDecimal zero = new BigDecimal(0);

        if (r.compareTo(zero) <= 0) {
            x = x.negate();
            y = y.negate();
            r = r.negate();
        }

        var mc = new MathContext(Math.max(Math.max(y.precision(), r.precision()), 2), RoundingMode.HALF_UP);

        if (x.compareTo(zero) >= 0 && y.compareTo(zero) >= 0
                && x.pow(2).add(y.pow(2)).sqrt(mc).compareTo(r) <= 0) {
            return true;
        } else if (x.compareTo(zero) <= 0 && y.compareTo(zero) <= 0
                && x.compareTo(r.divide(new BigDecimal("-2"), mc)) >= 0 && y.compareTo(r.negate()) >= 0) {
            return true;
        } else if (x.compareTo(zero) <= 0 && y.compareTo(zero) >= 0
                && y.compareTo(x.add(r.divide(new BigDecimal(2), mc))) <= 0) {
            return true;
        } else {
            return false;
        }
    }

}
