import Link from "next/link"
import "../Button/Button.css"
import { ComponentProps } from "react";
import Image from "next/image";

type LinkProps = ComponentProps<typeof Link> & {
  href: string;
  className?: string;
  icon?: string;
  img?: string;
  text: string;
  variant?: string;
  floating?: boolean;
  size?: "sm" | "md" | "lg"
}

const LinkButton = ({ 
  href,
  className = "",
  icon,
  img,
  variant = "primary",
  size = "md",
  text,
  floating = false,
  ...props }: LinkProps) => {
  return (
    <Link 
      href={href}
      className={`button btn-${variant} btn-${size} ${icon ? `btnIcon` : ""} ${floating ? "btn-floating" : ""} ${className} `}
      {...props}
    >
      <span className={icon ? "blind" : "buttonText"}>{text}</span>
      {icon && (
        <Image
          src={`/icons/icon_${icon}.svg`}
          width={16}
          height={16}
          alt=""
          className="btnImg"
        />
      )}
    </Link>
  )
}
export default LinkButton